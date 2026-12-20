package first.robot.mechanisms;

import static org.wpilib.units.Units.Seconds;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Trigger;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.discrete.DigitalInput;

/**
 * Rollers that pull a game piece in and push it out, with a sensor that sees the piece.
 *
 * <p>Exercise 3. Check with: ./gradlew test --tests "*Ex3*"
 */
public class Intake implements Mechanism {
  private static final double IN = 0.8;
  private static final double OUT = -0.8;

  private final PWMSparkMax rollers = new PWMSparkMax(2);
  private final DigitalInput beamBreak = new DigitalInput(2);

  /** True while the robot is holding a game piece. The sensor reads false when it is blocked. */
  public final Trigger hasPiece = new Trigger(() -> !beamBreak.get());

  public Intake() {
    setDefaultCommand(stop());
  }

  /** Keeps the rollers still. */
  public Command stop() {
    return runRepeatedly(() -> rollers.setThrottle(0)).named("Intake stop");
  }

  /** Exercise 3a: pull a piece in, and finish when we have it. */
  public Command collect() {
    // TODO: 1. start the rollers with IN
    //       2. wait until hasPiece
    //       3. make sure the rollers stop, even if the command is canceled (whenExited)
    return idle(); // replace this line
  }

  /** Exercise 3b: push the piece out for one second. */
  public Command eject() {
    return idle(); // TODO: replace this line. Hint: OUT, and coroutine.wait(Seconds.of(1))
  }

  /** Exercise 3c (stretch): shake a stuck piece loose. Out 0.2 s, in 0.2 s, three times. */
  public Command shake() {
    return idle(); // TODO: replace this line
  }
}
