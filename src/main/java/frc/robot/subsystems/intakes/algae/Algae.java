package frc.robot.subsystems.intakes.algae;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
<<<<<<< Updated upstream

public class Algae extends SubsystemBase {
    
=======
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
    mAlgae.goTo(position);
  }
  public void runAlgae(double speed) {
    mAlgae.runAlgae(speed);
  }
  public void reverseAlgae(double speed) {
    mAlgae.runAlgae(-speed);
  }
>>>>>>> Stashed changes
}
