package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.intakes.coral.Coral;

public class CoralCommand extends Command {

  private final Coral m_Coral;

  public CoralCommand(Coral coral) {
    m_Coral = coral;
  }

  @Override
  public void initialize() {
    m_Coral.intakeCoral();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return m_Coral.getCounts() < Constants.limitSwitchValue;
  }
}
