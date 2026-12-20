package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StretchStateMachineTest extends PracticeTest {
  private boolean button;

  @Test
  void ex10_cycle_waitsForTheButtonThenStartsOver() {
    schedule(robot.routines.cycle(() -> button));
    seconds(2);
    assertTrue(robot.sim.holdingPiece(), "First state: collect a piece");
    seconds(2);
    assertTrue(robot.sim.holdingPiece(), "Second state: keep it until the button is pressed");
    assertEquals(0, robot.sim.rollerThrottle(), 0.001);

    button = true;
    cycles(2);
    button = false;
    assertTrue(secondsUntil(() -> !robot.sim.holdingPiece(), 5) > 0, "Third state: score");
    assertTrue(secondsUntil(() -> robot.sim.holdingPiece(), 8) > 0, "Then collect again");
  }
}
