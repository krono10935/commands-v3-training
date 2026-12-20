package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import first.robot.mechanisms.Elevator;
import first.robot.opmodes.DriverControls;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.simulation.GamepadSim;

class Ex5DriverControlsTest extends PracticeTest {
  private GamepadSim gamepad;

  @BeforeEach
  void selectTeleop() {
    gamepad = new GamepadSim(0);
    gamepad.setButtonsMaximumIndex(21);
    gamepad.setAxesMaximumIndex(6);
    releaseEverything();
    selectOpMode(RobotMode.TELEOPERATED, true);
    new DriverControls(robot);
    cycles(2);
  }

  private void releaseEverything() {
    gamepad.setRightBumperButton(false);
    gamepad.setLeftBumperButton(false);
    gamepad.setFaceUpButton(false);
    gamepad.setFaceDownButton(false);
    gamepad.setLeftY(0);
    gamepad.setRightX(0);
    gamepad.notifyNewData();
  }

  @Test
  void ex5a_rightBumper_collectsOnlyWhileHeld() {
    gamepad.setRightBumperButton(true);
    gamepad.notifyNewData();
    cycles(5);
    assertTrue(robot.sim.rollerThrottle() > 0, "Holding the bumper should run the rollers");
    releaseEverything();
    cycles(3);
    assertEquals(0, robot.sim.rollerThrottle(), 0.001, "Letting go should stop them");
  }

  @Test
  void ex5b_oneTap_movesTheElevatorAllTheWay() {
    gamepad.setFaceUpButton(true);
    gamepad.notifyNewData();
    cycles(3);
    releaseEverything();
    seconds(4);
    assertEquals(Elevator.TOP, robot.sim.height(), 0.05, "One tap should go all the way up");

    gamepad.setFaceDownButton(true);
    gamepad.notifyNewData();
    cycles(3);
    releaseEverything();
    seconds(4);
    assertEquals(Elevator.BOTTOM, robot.sim.height(), 0.05, "One tap should go all the way down");
  }

  @Test
  void ex5c_leftBumper_ejectsOnlyWithAPiece() {
    gamepad.setLeftBumperButton(true);
    gamepad.notifyNewData();
    cycles(5);
    assertEquals(0, robot.sim.rollerThrottle(), 0.001, "No piece, so the rollers stay still");
    releaseEverything();
    cycles(2);

    schedule(robot.intake.collect());
    seconds(1.5);
    assertTrue(robot.sim.holdingPiece());
    gamepad.setLeftBumperButton(true);
    gamepad.notifyNewData();
    cycles(5);
    assertTrue(robot.sim.rollerThrottle() < 0, "Now there is a piece, so eject it");
    releaseEverything();
    seconds(1.5);
    assertFalse(robot.sim.holdingPiece());
  }

  @Test
  void demo_bindingsDisappearWhenTheOpModeEnds() {
    selectOpMode(RobotMode.AUTONOMOUS, true);
    cycles(2);
    gamepad.setFaceUpButton(true);
    gamepad.notifyNewData();
    seconds(2);
    assertEquals(Elevator.BOTTOM, robot.sim.height(), 0.05);
  }
}
