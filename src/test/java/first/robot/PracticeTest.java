package first.robot;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.function.BooleanSupplier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.driverstation.internal.DriverStationBackend;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.hardware.hal.OpModeOption;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.simulation.DriverStationSim;
import org.wpilib.simulation.SimHooks;

/**
 * Shared setup for every exercise test. It drives the scheduler by hand, one 20 ms cycle at a time,
 * with a pretend clock. You do not need to change this file.
 */
public abstract class PracticeTest {
  private static Robot sharedRobot;
  private static long nextOpModeId = 1000;

  private final PrintStream realOut = System.out;
  private ByteArrayOutputStream printed;

  protected Robot robot;

  @BeforeEach
  void setUp() {
    HAL.initialize();
    SimHooks.pauseTiming();
    if (sharedRobot == null) {
      sharedRobot = new Robot();
      DriverStationBackend.observeUserProgramStarting();
    }
    robot = sharedRobot;
    robot.sim.reset();
    printed = new ByteArrayOutputStream();
    System.setOut(new PrintStream(printed, true));
    setMode(RobotMode.UNKNOWN, 0, true);
    cycles(1);
  }

  @AfterEach
  void tearDown() {
    Scheduler.getDefault().cancelAll();
    setMode(RobotMode.UNKNOWN, 0, false);
    cycles(2);
    System.setOut(realOut);
    realOut.print(printed);
  }

  /** Runs some scheduler cycles. 50 cycles are one second. */
  protected void cycles(int count) {
    for (int i = 0; i < count; i++) {
      robot.robotPeriodic();
      robot.sim.update();
      SimHooks.stepTiming(0.02);
    }
  }

  protected void seconds(double seconds) {
    cycles((int) Math.round(seconds * 50));
  }

  protected void schedule(Command command) {
    Scheduler.getDefault().schedule(command);
  }

  protected boolean isActive(Command command) {
    return Scheduler.getDefault().isScheduledOrRunning(command);
  }

  /** Runs until the condition is true. Returns the seconds it took, or -1 if it never happened. */
  protected double secondsUntil(BooleanSupplier condition, double limit) {
    int max = (int) Math.round(limit * 50);
    for (int i = 0; i <= max; i++) {
      if (condition.getAsBoolean()) {
        return i / 50.0;
      }
      cycles(1);
    }
    return -1;
  }

  /** Everything the code printed so far, one entry per line. */
  protected List<String> printedLines() {
    return printed.toString().lines().toList();
  }

  protected void setMode(RobotMode mode, long opModeId, boolean enabled) {
    DriverStationSim.setDsAttached(true);
    DriverStationSim.setRobotMode(mode);
    DriverStationSim.setOpMode(opModeId);
    DriverStationSim.setEnabled(enabled);
    DriverStationSim.notifyNewData();
  }

  /** Selects a new OpMode, the way the Driver Station does. */
  protected void selectOpMode(RobotMode mode, boolean enabled) {
    setMode(mode, OpModeOption.makeId(mode, nextOpModeId++), enabled);
  }
}
