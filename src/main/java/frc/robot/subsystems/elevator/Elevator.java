package frc.robot.subsystems.elevator;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Elevator extends SubsystemBase {

  ElevatorIO mElevator;
  ElevatorIOInputsAutoLogged elevatorInputs = new ElevatorIOInputsAutoLogged();

  public Elevator(ElevatorIO elevatorIO) {
    mElevator = elevatorIO;
  }

  @Override
  public void periodic() {
    mElevator.updateInputs(elevatorInputs);
    Logger.processInputs("Elevator/Elevator", elevatorInputs);
  }

  public void stop() {
    mElevator.stop();
  }

  public void goUp() {
    mElevator.goUp();
  }

  public void goDown() {
    mElevator.goDown();
  }

  public void setTargetVelocity() {
    mElevator.setTargetVelocity();
  }

  public boolean getLimitState() {
    return mElevator.getLimitState();
  }

  public double getPosition() {
    return mElevator.getPosition();
  }

  public void setPosition(double position) {
    mElevator.setTargetPosition(position);
  }

  public void setVoltage(double voltage) {
    mElevator.setVoltage(voltage);
  }

  public void resetEncoders() {
    mElevator.resetEncoder();
  }

  public boolean elevatorReached(Double setpoint) {
    double dist = mElevator.getPosition() - setpoint;
    return Math.abs(dist) < 0.5;
  }
}
