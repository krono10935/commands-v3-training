package first.robot.opmodes;

import first.robot.Robot;
import first.robot.mechanisms.Elevator;
import first.robot.mechanisms.Intake;

import org.wpilib.command3.Mechanism;
import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Teleop;

/**
 * Exercise 5: what each button does while a human is driving.
 *
 * <p>Check with: ./gradlew test --tests "*Ex5*"
 */
@Teleop
public class DriverControls implements OpMode {
  public DriverControls(Robot robot) {
    // Only while this OpMode is selected, the joysticks drive the robot.
    robot.drivetrain.setDefaultCommand(
        robot.drivetrain.arcade(() -> -robot.driver.getLeftY(), () -> robot.driver.getRightX()));

    // 5a: hold the right bumper to collect. Letting go cancels.
    // TODO. Hint: robot.driver.rightBumper()
    robot.driver.rightBumper().whileTrue(robot.intake.collect());

    // 5b: press the face-up button once to raise the elevator, face-down to lower it.
    // TODO. Hint: faceUp(), faceDown(), Elevator.TOP, Elevator.BOTTOM
    robot.driver.faceUp().onTrue(robot.elevator.goTo(Elevator.TOP));
    robot.driver.faceDown().onTrue(robot.elevator.goTo(Elevator.BOTTOM));
    // 5c: eject only when the left bumper is pressed AND we have a piece.
    // TODO. Hint: one trigger can be combined with another using .and(...)
    robot.driver.leftBumper().and(robot.intake.hasPiece).onTrue(robot.intake.eject());
  }
}
