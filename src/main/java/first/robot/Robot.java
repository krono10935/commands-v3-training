package first.robot;

import first.robot.mechanisms.Drivetrain;
import first.robot.mechanisms.Elevator;
import first.robot.mechanisms.Intake;
import first.robot.sim.PracticeSim;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.framework.OpModeRobot;

/** Owns every mechanism and the driver's gamepad. */
public class Robot extends OpModeRobot {
  public final Drivetrain drivetrain = new Drivetrain();
  public final Elevator elevator = new Elevator();
  public final Intake intake = new Intake();

  public final ScoringRoutines routines = new ScoringRoutines(drivetrain, elevator, intake);

  public final CommandGamepad driver = new CommandGamepad(0);

  /** Pretends to be the real world when there is no real robot. */
  public final PracticeSim sim = new PracticeSim();

  /** Called every 20 ms. This one line is what makes every command run. */
  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
  }

  @Override
  public void simulationPeriodic() {
    sim.update();
  }
}
