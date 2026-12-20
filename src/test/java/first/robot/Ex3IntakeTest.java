package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.wpilib.command3.Scheduler;

class Ex3IntakeTest extends PracticeTest {
  @Test
  void ex3a_collect_runsUntilThereIsAPiece() {
    var collect = robot.intake.collect();
    schedule(collect);
    cycles(5);
    assertTrue(robot.sim.rollerThrottle() > 0, "The rollers should spin inward");
    double time = secondsUntil(() -> !isActive(collect), 3);
    assertTrue(time > 0, "The command should finish once the sensor sees the piece");
    assertTrue(robot.sim.holdingPiece(), "The command finished before the piece was inside");
    assertEquals(0, robot.sim.rollerThrottle(), 0.001, "The rollers should stop at the end");
  }

  @Test
  void ex3a_collect_stopsTheRollersWhenCanceled() {
    var collect = robot.intake.collect();
    schedule(collect);
    cycles(5);
    assertTrue(robot.sim.rollerThrottle() > 0, "The rollers should spin inward");
    Scheduler.getDefault().cancel(collect);
    assertEquals(
        0, robot.sim.rollerThrottle(), 0.001, "Canceled halfway: did you use whenExited?");
  }

  @Test
  void ex3b_eject_runsOutwardForOneSecond() {
    schedule(robot.intake.collect());
    seconds(1.5);
    var eject = robot.intake.eject();
    schedule(eject);
    cycles(5);
    assertTrue(robot.sim.rollerThrottle() < 0, "The rollers should spin outward");
    double time = secondsUntil(() -> !isActive(eject), 3);
    assertEquals(0.9, time, 0.1, "The command should last one second");
    assertFalse(robot.sim.holdingPiece());
    assertEquals(0, robot.sim.rollerThrottle(), 0.001);
  }

  @Test
  void ex3c_shake_changesDirectionSixTimes() {
    var shake = robot.intake.shake();
    schedule(shake);
    int changes = 0;
    double last = 0;
    for (int i = 0; i < 100 && isActive(shake); i++) {
      cycles(1);
      double now = Math.signum(robot.sim.rollerThrottle());
      if (now != 0 && now != last) {
        changes++;
      }
      last = now;
    }
    assertEquals(6, changes, "Expected out, in, out, in, out, in");
    assertFalse(isActive(shake), "It never finished");
    assertEquals(0, robot.sim.rollerThrottle(), 0.001);
  }
}
