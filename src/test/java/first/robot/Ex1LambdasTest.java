package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import first.robot.exercises.Ex1Lambdas;
import java.util.List;
import org.junit.jupiter.api.Test;

class Ex1LambdasTest extends PracticeTest {
  private double voltage = 12.6;

  @Test
  void ex1a_cheer_printsOnlyWhenRun() {
    Runnable cheer = Ex1Lambdas.cheer();
    assertTrue(printedLines().isEmpty(), "Nothing should print until somebody calls run()");
    cheer.run();
    assertEquals(List.of("Go team!"), printedLines());
  }

  @Test
  void ex1b_shout_usesItsInput() {
    Ex1Lambdas.shout().accept("drive");
    assertEquals(List.of("DRIVE"), printedLines());
  }

  @Test
  void ex1c_lowBattery_asksAgainEveryTime() {
    var low = Ex1Lambdas.lowBattery(() -> voltage);
    assertFalse(low.getAsBoolean(), "12.6 V is not low");
    voltage = 11.2;
    assertTrue(low.getAsBoolean(), "The voltage dropped to 11.2 V, so the answer should change");
  }

  @Test
  void ex1d_repeat_runsTheAction() {
    Ex1Lambdas.repeat(3, () -> System.out.println("beep"));
    assertEquals(List.of("beep", "beep", "beep"), printedLines());
  }
}
