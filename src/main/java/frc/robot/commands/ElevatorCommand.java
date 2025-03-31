package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;

public class ElevatorCommand extends Command {
  private final Elevator m_Elevator;
  private final double m_setpoint;

  public ElevatorCommand(Elevator elevator, double setpoint) {
    m_Elevator = elevator;
    m_setpoint = setpoint;
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return (Math.abs(m_Elevator.getPosition() - m_setpoint) < 1.3);
  }
}
