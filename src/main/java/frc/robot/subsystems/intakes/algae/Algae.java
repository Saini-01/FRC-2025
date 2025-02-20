package frc.robot.subsystems.intakes.algae;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Algae extends SubsystemBase {
  private final AlgaeIO mAlgae;
  private final AlgaeIOInputsAutoLogged algaeInputs = new AlgaeIOInputsAutoLogged();

  public Algae(AlgaeIO algaeIO) {
    mAlgae = algaeIO;
  }

  @Override
  public void periodic() {
    mAlgae.updateInputs(algaeInputs);
    Logger.processInputs("Algae/Algae", algaeInputs);
  }

  public void stop() {
    mAlgae.stop();
  }

  public void setPosition(double position) {
    mAlgae.setPivot(position);
  }

  public void runAlgae(double speed) {
    mAlgae.runIntake(speed);
  }

  public void stopPivot() {
    mAlgae.stopPivot();
  }

  public void stopIntake() {
    mAlgae.stopIntake();
  }

  public void reverseAlgae(double speed) {
    mAlgae.runIntake(-speed);
  }

  public void setPivotSpeed(double speed) {
    mAlgae.setPivotSpeed(speed);
  }
}
