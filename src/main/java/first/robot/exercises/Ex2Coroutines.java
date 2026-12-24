package first.robot.exercises;

import static org.wpilib.units.Units.Seconds;

import java.util.function.BooleanSupplier;
import org.wpilib.command3.Command;

/** Exercise 2: commands that need no hardware. Check with: ./gradlew test --tests "*Ex2*" */
public class Ex2Coroutines {
  /** Worked example: prints one number per scheduler cycle. */
  public static Command count(String name, int times) {
    return Command.noRequirements(coroutine -> {
          for (int i = 1; i <= times; i++) {
            System.out.println(name + " " + i);
            coroutine.yield();
          }
        })
        .named("Count " + name);
  }

  /** 2a: print from, from-1, ... 1 with one second between numbers, then "Liftoff!". */
  public static Command countdown(int from) {
    return Command.noRequirements(coroutine -> {
            for(int i = from; i>= 1; i--){
              System.out.println(i);
              coroutine.wait(Seconds.of(1));
            }
            System.out.println("Liftoff!");
        })
        .named("Countdown from " + from);
  }

  /** 2b: wait until the condition is true, then print "Ready!". */
  public static Command announceWhen(BooleanSupplier condition) {
    return Command.noRequirements(coroutine -> {
        coroutine.waitUntil(condition);
        System.out.println("Ready!");
        // TODO. Hint: one coroutine method does all the waiting
      }).named("Announce when ready");
  }
}
