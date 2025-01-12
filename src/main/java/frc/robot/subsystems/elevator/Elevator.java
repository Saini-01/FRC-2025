package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase {

  ElevatorIO mElevator;
  ElevatorIOInputsAutoLogged elevatorInputs = new ElevatorIOInputsAutoLogged();

  public Elevator(ElevatorIO elevatorIO) {
    mElevator = elevatorIO;
  }

  @Override
  public void periodic() {
    mElevator.updateInputs(elevatorInputs);
    Logger.processInputs("Shooter/Shooter", elevatorInputs);
  }

  public void stop() {
    mElevator.stop();
  }

  public void setPosition(double position) {
    mElevator.goTo(position);
  }
}
