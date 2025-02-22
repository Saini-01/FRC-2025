package frc.robot.subsystems.intakes.coral;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Coral extends SubsystemBase {
  private final CoralIO m_coral;
  private final CoralIOInputsAutoLogged coralInputs = new CoralIOInputsAutoLogged();

  public Coral(CoralIO coralIO) {
    m_coral = coralIO;
  }

  @Override
  public void periodic() {
    m_coral.updateInputs(coralInputs);
    Logger.processInputs("Coral/Coral", coralInputs);
  }

  public void stop() {
    m_coral.stopAll();
  }

  // public void stopIntake() {
  //   m_coral.stopIntake();
  // }

  // public void runIntake(double intakeSpeed) {
  //   m_coral.runIntake(intakeSpeed);
  // }

  public void setSpeed(double speed) {
    m_coral.setSpeed(speed);
  }
}
