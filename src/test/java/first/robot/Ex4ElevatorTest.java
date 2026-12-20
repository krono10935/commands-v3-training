package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import first.robot.mechanisms.Elevator;
import org.junit.jupiter.api.Test;

class Ex4ElevatorTest extends PracticeTest {
  @Test
  void ex4b_goTo_reachesTheTopAndFinishes() {
    var goTo = robot.elevator.goTo(Elevator.TOP);
    schedule(goTo);
    cycles(1);
    assertTrue(isActive(goTo), "It finished in one cycle. Is there a yield inside the loop?");
    double time = secondsUntil(() -> !isActive(goTo), 5);
    assertTrue(time > 0, "goTo should finish when the elevator arrives");
    assertEquals(Elevator.TOP, robot.sim.height(), 0.03);
  }

  @Test
  void ex4a_holdPosition_isTheDefaultAndStopsTheSagging() {
    robot.sim.setHeight(1.0);
    seconds(3);
    assertEquals(1.0, robot.sim.height(), 0.03, "It sagged. Is holdPosition the default command?");
  }
}
