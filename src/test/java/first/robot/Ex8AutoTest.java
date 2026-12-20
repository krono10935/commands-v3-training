package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import first.robot.opmodes.ScoreAuto;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.hal.RobotMode;

class Ex8AutoTest extends PracticeTest {
  @Test
  void ex8_auto_waitsForEnableThenScores() {
    selectOpMode(RobotMode.AUTONOMOUS, false);
    cycles(2);
    new ScoreAuto(robot);
    seconds(1);
    assertEquals(0, robot.sim.distance(), 0.01, "The robot moved while it was disabled");

    org.wpilib.simulation.DriverStationSim.setEnabled(true);
    org.wpilib.simulation.DriverStationSim.notifyNewData();
    assertTrue(secondsUntil(() -> robot.sim.distance() > 1.9, 5) > 0, "It never drove out");
    assertTrue(secondsUntil(() -> robot.sim.holdingPiece(), 5) >= 0, "It never got a piece");
    assertTrue(secondsUntil(() -> robot.sim.height() > 1.1, 8) > 0, "It never raised the elevator");
    assertEquals(0, robot.sim.distance(), 0.15, "It should drive back before scoring");
    assertTrue(secondsUntil(() -> !robot.sim.holdingPiece(), 5) > 0, "It never scored");
    assertFalse(robot.sim.holdingPiece());
  }

  @Test
  void ex8_auto_stopsWhenAutonomousEnds() {
    selectOpMode(RobotMode.AUTONOMOUS, true);
    cycles(2);
    new ScoreAuto(robot);
    seconds(0.5);
    assertTrue(robot.sim.driveThrottle() > 0, "Auto should be driving by now");
    selectOpMode(RobotMode.TELEOPERATED, true);
    cycles(3);
    assertEquals(0, robot.sim.driveThrottle(), 0.001, "Auto must not continue into teleop");
  }
}
