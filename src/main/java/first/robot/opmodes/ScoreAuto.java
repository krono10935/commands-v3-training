package first.robot.opmodes;

import first.robot.Robot;
import org.wpilib.command3.Command;
import org.wpilib.command3.Trigger;
import org.wpilib.driverstation.RobotState;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.OpMode;

/**
 * Exercise 8: drive out and collect, drive back, score.
 *
 * <p>Check with: ./gradlew test --tests "*Ex8*"
 */
@Autonomous
public class ScoreAuto implements OpMode {
  private final Robot robot;

  public ScoreAuto(Robot robot) {
    this.robot = robot;

    // The constructor runs when the mode is selected, before the match starts.
    // This trigger fires when the robot is enabled.
    new Trigger(RobotState::isEnabled).onTrue(collectAndScore());
  }

  public Command collectAndScore() {
    return Command.noRequirements(coroutine -> {
          // TODO: 1. drive 2 meters forward while collecting
          //       2. drive 2 meters back
          //       3. if we have a piece, score it
        })
        .named("Collect and score");
  }
}
