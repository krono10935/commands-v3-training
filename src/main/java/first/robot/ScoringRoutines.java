package first.robot;

import static org.wpilib.units.Units.Seconds;

import first.robot.mechanisms.Drivetrain;
import first.robot.mechanisms.Elevator;
import first.robot.mechanisms.Intake;
import java.util.function.BooleanSupplier;
import org.wpilib.command3.Command;
import org.wpilib.command3.Coroutine.WaitResult;
import org.wpilib.command3.StateMachine;
import org.wpilib.command3.StateMachine.State;

/**
 * Commands that use more than one mechanism.
 *
 * <p>Exercises 6 and 7. Check with: ./gradlew test --tests "*Ex6*"
 */
public class ScoringRoutines {
  private final Drivetrain drivetrain;
  private final Elevator elevator;
  private final Intake intake;

  public ScoringRoutines(Drivetrain drivetrain, Elevator elevator, Intake intake) {
    this.drivetrain = drivetrain;
    this.elevator = elevator;
    this.intake = intake;
  }

  /** Exercise 6a: elevator to the top, THEN eject, THEN elevator to the bottom. */
  public Command score() {
    return Command.noRequirements(coroutine -> {
          // TODO: three lines, in order
        })
        .named("Score");
  }

  /** Exercise 6b: drive forward WHILE the intake collects. Finish when both are done. */
  public Command driveAndCollect(double meters) {
    return Command.noRequirements(coroutine -> {
          // TODO: one line
        })
        .named("Drive and collect");
  }

  /** Exercise 7: try to collect, but give up after 2 seconds and clear the intake. */
  public Command safeCollect() {
    return Command.noRequirements(coroutine -> {
          // TODO: 1. start collecting in the background
          //       2. WaitResult result = coroutine.waitUntil(condition, Seconds.of(2));
          //       3. if result.timedOut(), print "No piece! Clearing the intake." and eject
        })
        .named("Safe collect");
  }

  /** Exercise 10 (stretch): collect, hold the piece until the button, score, start over. */
  public Command cycle(BooleanSupplier scoreButton) {
    // TODO: a StateMachine with three states: collecting, carrying, scoring
    return intake.idle(); // replace this line
  }
}
