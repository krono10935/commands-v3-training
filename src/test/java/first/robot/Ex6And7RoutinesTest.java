package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import first.robot.mechanisms.Elevator;
import org.junit.jupiter.api.Test;

class Ex6And7RoutinesTest extends PracticeTest {
  @Test
  void ex6a_score_ejectsAtTheTop() {
    schedule(robot.intake.collect());
    seconds(1.5);
    var score = robot.routines.score();
    schedule(score);
    assertTrue(
        secondsUntil(() -> robot.sim.rollerThrottle() < 0, 5) > 0, "score() never ejected");
    assertTrue(robot.sim.height() > 1.1, "It ejected before the elevator was at the top");
    assertTrue(secondsUntil(() -> !isActive(score), 6) > 0, "score() never finished");
    assertEquals(Elevator.BOTTOM, robot.sim.height(), 0.05, "The elevator should end at the bottom");
    assertFalse(robot.sim.holdingPiece());
  }

  @Test
  void ex6b_driveAndCollect_doesBothAtOnce() {
    var command = robot.routines.driveAndCollect(3);
    schedule(command);
    cycles(5);
    assertTrue(robot.sim.driveThrottle() > 0, "The robot should be driving");
    assertTrue(robot.sim.rollerThrottle() > 0, "The rollers should be running at the same time");
    assertTrue(secondsUntil(() -> !isActive(command), 6) > 0, "It never finished");
    assertEquals(3, robot.sim.distance(), 0.1, "It should finish only after the whole drive");
    assertTrue(robot.sim.holdingPiece());
  }

  @Test
  void ex7_safeCollect_worksNormally() {
    var command = robot.routines.safeCollect();
    schedule(command);
    double time = secondsUntil(() -> !isActive(command), 5);
    assertTrue(time > 0.5 && time < 1.5, "With a piece it should finish after about one second");
    assertTrue(robot.sim.holdingPiece());
  }

  @Test
  void ex7_safeCollect_givesUpAfterTwoSeconds() {
    robot.sim.pieceAvailable = false;
    var command = robot.routines.safeCollect();
    schedule(command);
    seconds(1.8);
    assertTrue(robot.sim.rollerThrottle() > 0, "It should still be trying at 1.8 seconds");
    seconds(0.5);
    assertTrue(robot.sim.rollerThrottle() < 0, "After the timeout it should eject");
    assertTrue(secondsUntil(() -> !isActive(command), 3) > 0, "It never finished");
    assertTrue(printedLines().contains("No piece! Clearing the intake."));
  }
}
