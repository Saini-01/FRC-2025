package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.intakes.coral.Coral;

public class LimitSwitchCommand extends Command {
  private final Coral m_Coral;

  public LimitSwitchCommand(Coral coral) {
    m_Coral = coral;
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return m_Coral.getLimitState();
  }
}
