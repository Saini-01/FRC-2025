package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Constants;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.intakes.algae.Algae;
import frc.robot.subsystems.intakes.coral.Coral;

public class UtilCommands {
  public static Command intakeCoral(Coral coral) {
    return Commands.runEnd(() -> coral.setSpeed(-0.15), () -> coral.stop(), coral)
        .raceWith(new LimitSwitchCommand(coral))
        .andThen(Commands.runOnce(() -> coral.resetEncoder()))
        .andThen(Commands.runEnd(() -> coral.intakeCoral(), () -> coral.stop(), coral));
  }

  public static Command scoreL4(Coral coral, Elevator elevator) {
    return new SequentialCommandGroup(
        new InstantCommand(() -> elevator.setPosition(Constants.Elevator.L4), elevator)
            .andThen(new WaitCommand(3.0))
            .andThen(() -> coral.setSpeed(-0.15)));
  }

  public static Command scoreL3(Coral coral, Elevator elevator) {
    return new SequentialCommandGroup(
        new InstantCommand(() -> elevator.setPosition(Constants.Elevator.L3), elevator)
            .andThen(new WaitCommand(3.0))
            .andThen(() -> coral.setSpeed(-0.15)));
  }

  public static Command scoreL2(Coral coral, Elevator elevator) {
    return new SequentialCommandGroup(
        new InstantCommand(() -> elevator.setPosition(Constants.Elevator.L2), elevator)
            .andThen(new WaitCommand(3.0))
            .andThen(() -> coral.setSpeed(-0.15)));
  }

  public static Command scoreProcessor(Algae algae, Elevator elevator) {
    return new SequentialCommandGroup(
        new InstantCommand(() -> elevator.setPosition(Constants.Elevator.processor), elevator)
            .andThen(new WaitCommand(3.0))
            .andThen(() -> algae.runAlgae(0.2)));
  }
}
