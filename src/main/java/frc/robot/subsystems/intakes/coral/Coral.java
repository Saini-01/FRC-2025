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

  public void resetEncoder() {
    m_coral.resetEncoder();
  }

  public void setSpeed(double speed) {
    m_coral.setSpeed(speed);
  }

  public void intakeCoral() {
    m_coral.limitCoral();
  }

  public boolean getLimitState() {
    return m_coral.getLimitState();
  }

  public double getCounts() {
    return m_coral.getCounts();
  }
}
