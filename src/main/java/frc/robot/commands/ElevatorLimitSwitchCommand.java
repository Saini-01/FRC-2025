package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;

public class ElevatorLimitSwitchCommand extends Command {
  private final Elevator m_Elevator;

  public ElevatorLimitSwitchCommand(Elevator elevator) {
    m_Elevator = elevator;
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return m_Elevator.getLimitState();
  }
}
