package first.robot.mechanisms;

import java.util.function.DoubleSupplier;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.rotation.QuadratureEncoder;

/**
 * A complete, finished mechanism. Read this one first: the Intake and the Elevator follow the same
 * pattern.
 *
 * <p>The pattern: private hardware, private helper methods, public methods that return commands.
 */
public class Drivetrain implements Mechanism {
  // 1. Hardware is private. Nobody outside this class can touch a motor.
  private final PWMSparkMax leftMotor = new PWMSparkMax(0);
  private final PWMSparkMax rightMotor = new PWMSparkMax(1);
  private final QuadratureEncoder encoder = new QuadratureEncoder(0, 1);

  public Drivetrain() {
    encoder.setDistancePerPulse(0.001); // one pulse is one millimeter

    // 2. The default command runs whenever nothing else needs this mechanism.
    setDefaultCommand(stop());
  }

  // 3. Reading a sensor is safe, so this can be public.
  public double getDistance() {
    return encoder.getDistance();
  }

  // 4. Moving a motor is not safe, so this is private.
  private void drive(double forward, double turn) {
    leftMotor.setThrottle(forward + turn);
    rightMotor.setThrottle(forward - turn);
  }

  // 5. Everything that moves the robot is a public method that returns a Command.

  /** Keeps the robot still until another command needs the drivetrain. */
  public Command stop() {
    return runRepeatedly(() -> drive(0, 0)).named("Drivetrain stop");
  }

  /** Drives with two joystick values that are read again every 20 ms. */
  public Command arcade(DoubleSupplier forward, DoubleSupplier turn) {
    return runRepeatedly(() -> drive(forward.getAsDouble(), turn.getAsDouble()))
        .named("Arcade drive");
  }

  /** Drives a distance in meters, then finishes. Negative distances drive backward. */
  public Command driveDistance(double meters) {
    return run(coroutine -> {
          double target = getDistance() + meters;
          drive(Math.signum(meters) * 0.5, 0);
          if (meters > 0) {
            coroutine.waitUntil(() -> getDistance() >= target);
          } else {
            coroutine.waitUntil(() -> getDistance() <= target);
          }
        })
        .whenExited(() -> drive(0, 0))
        .named("Drive " + meters + " m");
  }
}
