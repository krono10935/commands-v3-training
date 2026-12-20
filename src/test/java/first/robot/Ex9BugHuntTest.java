package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import first.robot.exercises.Ex9BugHunt;
import first.robot.mechanisms.Elevator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Ex9BugHuntTest extends PracticeTest {
  private Ex9BugHunt hunt;

  @BeforeEach
  void create() {
    hunt = new Ex9BugHunt(robot.drivetrain, robot.elevator, robot.intake);
  }

  @Test
  void bug1_printsWhenItRunsNotWhenItIsBuilt() {
    var command = hunt.announceScore();
    assertTrue(printedLines().isEmpty(), "It printed before anybody scheduled it");
    schedule(command);
    cycles(2);
    assertTrue(printedLines().contains("Scoring!"));
  }

  @Test
  void bug2_ejectsOnlyAtTheTop() {
    schedule(hunt.scoreHigh());
    assertTrue(secondsUntil(() -> robot.sim.rollerThrottle() < 0, 5) > 0, "It never ejected");
    assertTrue(robot.sim.height() > 1.1, "It ejected while the elevator was still low");
  }

  @Test
  void bug3_elevatorActuallyGoesUp() {
    schedule(hunt.raise());
    seconds(3);
    assertEquals(Elevator.TOP, robot.sim.height(), 0.05, "The elevator hardly moved");
  }

  @Test
  void bug4_reportsOncePerCycle() {
    schedule(hunt.reportHeight());
    cycles(10);
    int lines = printedLines().size();
    assertTrue(lines > 5 && lines < 15, "Expected about 10 lines in 10 cycles, got " + lines);
  }

  @Test
  void bug5_drivesOutBeforeComingBack() {
    var command = hunt.outAndBack();
    schedule(command);
    assertTrue(secondsUntil(() -> robot.sim.distance() > 0.95, 4) > 0, "It never drove out");
    assertTrue(secondsUntil(() -> !isActive(command), 6) > 0, "It never finished");
    assertEquals(0, robot.sim.distance(), 0.1);
  }
}
