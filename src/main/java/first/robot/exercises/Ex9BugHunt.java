package first.robot.exercises;

import first.robot.mechanisms.Drivetrain;
import first.robot.mechanisms.Elevator;
import first.robot.mechanisms.Intake;
import org.wpilib.command3.Command;

/**
 * Exercise 9: five commands that compile and do the wrong thing. For each one, say what will happen
 * BEFORE you run the check, then fix it. Check with: ./gradlew test --tests "*Ex9*"
 */
public class Ex9BugHunt {
  private final Drivetrain drivetrain;
  private final Elevator elevator;
  private final Intake intake;

  public Ex9BugHunt(Drivetrain drivetrain, Elevator elevator, Intake intake) {
    this.drivetrain = drivetrain;
    this.elevator = elevator;
    this.intake = intake;
  }

  /** Bug 1. Expected: print "Scoring!" when the robot starts scoring. */
  public Command announceScore() {
    System.out.println("Scoring!");
    return Command.noRequirements(coroutine -> {
          coroutine.await(intake.eject());
        })
        .named("Announce score");
  }

  /** Bug 2. Expected: raise the elevator to the top, and only then eject. */
  public Command scoreHigh() {
    return Command.noRequirements(coroutine -> {
          coroutine.fork(elevator.goTo(Elevator.TOP));
          coroutine.await(intake.eject());
        })
        .named("Score high");
  }

  /** Bug 3. Expected: the elevator goes to the top. */
  public Command raise() {
    return Command.noRequirements(coroutine -> {
          coroutine.fork(elevator.goTo(Elevator.TOP));
        })
        .named("Raise");
  }

  /** Bug 4. Expected: print the height once every 20 ms, for one second. */
  public Command reportHeight() {
    return Command.noRequirements(coroutine -> {
          for (int i = 0; i < 50; i++) {
            System.out.println("Height: " + elevator.getHeight());
          }
        })
        .named("Report height");
  }

  /** Bug 5. Expected: drive 1 meter forward, then 1 meter back. */
  public Command outAndBack() {
    return Command.noRequirements(coroutine -> {
          coroutine.fork(drivetrain.driveDistance(1));
          coroutine.await(drivetrain.driveDistance(-1));
        })
        .named("Out and back");
  }
}
