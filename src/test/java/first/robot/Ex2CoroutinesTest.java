package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import first.robot.exercises.Ex2Coroutines;
import java.util.List;
import org.junit.jupiter.api.Test;

class Ex2CoroutinesTest extends PracticeTest {
  private boolean ready;

  /** Not an exercise: run this one and look at what it prints. */
  @Test
  void demo_twoCommandsTakeTurns() {
    schedule(Ex2Coroutines.count("A", 3));
    schedule(Ex2Coroutines.count("B", 3));
    cycles(5);
    assertEquals(6, printedLines().size());
  }

  @Test
  void ex2a_countdown_waitsBetweenNumbers() {
    var command = Ex2Coroutines.countdown(3);
    schedule(command);
    cycles(1);
    assertEquals(List.of("3"), printedLines(), "Only the first number in the first cycle");
    seconds(1.1);
    assertEquals(List.of("3", "2"), printedLines(), "One new number after one second");
    seconds(2.2);
    assertEquals(List.of("3", "2", "1", "Liftoff!"), printedLines());
    assertFalse(isActive(command), "The command should finish after liftoff");
  }

  @Test
  void ex2b_announceWhen_waitsForTheCondition() {
    var command = Ex2Coroutines.announceWhen(() -> ready);
    schedule(command);
    seconds(1);
    assertTrue(printedLines().isEmpty(), "The condition is still false, so print nothing yet");
    ready = true;
    cycles(2);
    assertEquals(List.of("Ready!"), printedLines());
    assertFalse(isActive(command), "The command should finish after printing");
  }
}
