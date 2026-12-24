package first.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.rotation.Encoder;

/**
 * Lifts the intake. Gravity pulls it down whenever the motor is off.
 *
 * <p>Exercise 4. Check with: ./gradlew test --tests "*Ex4*"
 */
public class Elevator implements Mechanism {
  /** Heights in meters. */
  public static final double BOTTOM = 0.0;

  public static final double TOP = 1.2;

  /** Just enough power to cancel gravity. */
  private static final double HOLD = 0.1;

  private final PWMSparkMax motor = new PWMSparkMax(3);
  private final Encoder encoder = new Encoder(3, 4);

  public Elevator() {
    encoder.setDistancePerPulse(0.001); // one pulse is one millimeter
    setDefaultCommand(holdPosition());
  }

  public double getHeight() {
    return encoder.getDistance();
  }

  public boolean isAt(double meters) {
    return Math.abs(meters - getHeight()) < 0.02;
  }

  /** Sets the motor power for ONE 20 ms step toward a height. Call it again every step. */
  private void stepToward(double meters) {
    double error = meters - getHeight();
    motor.setThrottle(HOLD + Math.clamp(error * 4, -0.6, 0.6));
  }

  /** Exercise 4a: stay where you are, forever. */
  public Command holdPosition() {
    return runRepeatedly(() -> {
      motor.setThrottle(HOLD);
    }).named("Hold position"); // TODO: replace this line. Hint: look at Drivetrain.stop()
  }

  /** Exercise 4b: move to a height, and finish when we get there. */
  public Command goTo(double meters) {
    // TODO: while we are not at the height, take one step toward it.
    //       What must every loop inside a command do?
    return run(coro -> {
      while (!isAt(meters)) {
        stepToward(meters);
        coro.yield();
      }

    }).named("goTo"); // replace this line
  }
}
