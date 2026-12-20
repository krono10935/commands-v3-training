package first.robot.exercises;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleSupplier;

/** Exercise 1: plain Java, no robot yet. Check with: ./gradlew test --tests "*Ex1*" */
public class Ex1Lambdas {
  /** 1a: return code that prints "Go team!" when somebody runs it. */
  public static Runnable cheer() {
    return () -> {}; // TODO
  }

  /** 1b: return code that prints whatever message it is given, in capital letters. */
  public static Consumer<String> shout() {
    return message -> {}; // TODO. Hint: message.toUpperCase()
  }

  /** 1c: return a question: "is the voltage below 12 right now?" */
  public static BooleanSupplier lowBattery(DoubleSupplier voltage) {
    return () -> false; // TODO. Hint: voltage.getAsDouble()
  }

  /** 1d: run the given code a number of times. */
  public static void repeat(int times, Runnable action) {
    // TODO. Hint: action.run()
  }
}
