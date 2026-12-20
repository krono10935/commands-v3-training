package first.robot.sim;

import org.wpilib.simulation.DIOSim;
import org.wpilib.simulation.PWMMotorControllerSim;
import org.wpilib.simulation.QuadratureEncoderSim;

/**
 * A tiny pretend world, so the code can be tested without a robot. You do not need to read or
 * change this file.
 */
public class PracticeSim {
  private static final double DT = 0.02;

  private final PWMMotorControllerSim left = new PWMMotorControllerSim(0);
  private final PWMMotorControllerSim right = new PWMMotorControllerSim(1);
  private final PWMMotorControllerSim rollers = new PWMMotorControllerSim(2);
  private final PWMMotorControllerSim elevator = new PWMMotorControllerSim(3);

  private final QuadratureEncoderSim driveEncoder = QuadratureEncoderSim.createForChannel(0);
  private final DIOSim beamBreak = new DIOSim(2);
  private final QuadratureEncoderSim elevatorEncoder = QuadratureEncoderSim.createForChannel(3);

  private double distance;
  private double height;
  private double rollerTime;
  private boolean holdingPiece;

  /** Set to false to pretend there is no game piece on the floor. */
  public boolean pieceAvailable = true;

  public PracticeSim() {
    reset();
  }

  public void reset() {
    distance = 0;
    height = 0;
    rollerTime = 0;
    holdingPiece = false;
    pieceAvailable = true;
    publish();
  }

  /** Moves the pretend world forward by 20 ms. */
  public void update() {
    distance += (left.getThrottle() + right.getThrottle()) / 2 * 3.0 * DT;

    // Throttle 0.1 exactly cancels gravity. Throttle 0 falls at 0.2 m/s.
    height = Math.clamp(height + (elevator.getThrottle() - 0.1) * 2.0 * DT, 0, 1.3);

    double roller = rollers.getThrottle();
    if (roller > 0.1 && !holdingPiece && pieceAvailable) {
      rollerTime += DT;
      if (rollerTime >= 1.0) {
        holdingPiece = true;
        rollerTime = 0;
      }
    } else if (roller < -0.1 && holdingPiece) {
      rollerTime += DT;
      if (rollerTime >= 0.5) {
        holdingPiece = false;
        rollerTime = 0;
      }
    } else {
      rollerTime = 0;
    }

    publish();
  }

  private void publish() {
    driveEncoder.setDistance(distance);
    elevatorEncoder.setDistance(height);
    beamBreak.setValue(!holdingPiece);
  }

  public double driveThrottle() {
    return (left.getThrottle() + right.getThrottle()) / 2;
  }

  public double rollerThrottle() {
    return rollers.getThrottle();
  }

  public double elevatorThrottle() {
    return elevator.getThrottle();
  }

  public double distance() {
    return distance;
  }

  public double height() {
    return height;
  }

  public void setHeight(double meters) {
    height = meters;
    publish();
  }

  public boolean holdingPiece() {
    return holdingPiece;
  }
}
