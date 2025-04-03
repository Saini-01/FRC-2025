package frc.robot.commands;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.path.PathPlannerPath;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Constants;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.intakes.algae.Algae;
import frc.robot.subsystems.intakes.coral.Coral;

public class UtilCommands {

  public static boolean overrideLimitSwitch = false;

  public static void toggleOverrideLimitSwitch() {
    overrideLimitSwitch = !overrideLimitSwitch;
  }

  public static boolean getLimitToggleState() {
    return overrideLimitSwitch;
  }

  public static Command intakeCoral(Coral coral) {
    return Commands.runEnd(() -> coral.setSpeed(-0.15), () -> coral.stop(), coral)
        .raceWith(new LimitSwitchCommand(coral))
        .andThen(Commands.runOnce(() -> coral.resetEncoder()))
        .andThen(Commands.runEnd(() -> coral.intakeCoral(), () -> coral.stop(), coral));
  }

  public static Command getRunToSetpoint(Elevator elevator, Coral coral, double setpoint) {
    if (overrideLimitSwitch) {
      return runToSetpoint(elevator, coral, setpoint);
    } else {
      return runToSetpointnoLimitSwitch(elevator, setpoint);
    }
  }

  public static Command runToSetpoint(Elevator elevator, Coral coral, double setpoint) {
    return new LimitSwitchCommand(coral)
        .andThen(new WaitCommand(0.1))
        .andThen(Commands.runOnce(() -> elevator.setPosition(setpoint), elevator));
  }

  public static Command runToSetpointnoLimitSwitch(Elevator elevator, double setpoint) {
    return new WaitCommand(0.1)
        .andThen(Commands.runOnce(() -> elevator.setPosition(setpoint), elevator));
  }

  public static Command runUp(Elevator elevator) {
    return Commands.run(() -> elevator.goUp(), elevator).withTimeout(0.1);
  }

  public static Command runDown(Elevator elevator) {
    return Commands.run(() -> elevator.goDown(), elevator).withTimeout(0.1);
  }

  // Has to end so next command can run
  public static Command intakeCoralAuto(Coral coral) {
    return Commands.runEnd(() -> coral.setSpeed(-0.15), () -> coral.stop(), coral)
        .raceWith(new LimitSwitchCommand(coral))
        .andThen(Commands.runOnce(() -> coral.resetEncoder()))
        .andThen(new CoralCommand(coral));
  }

  public static Command scoreL4(Coral coral, Elevator elevator) {
    return Commands.run(() -> elevator.setPosition(Constants.Elevator.L4), elevator)
        .raceWith(
            new WaitCommand(3)
                .andThen(
                    Commands.runEnd(
                            () -> coral.setSpeed(-0.15),
                            () -> {
                              coral.stop();
                              elevator.setPosition(Constants.Elevator.intake);
                            },
                            coral)
                        .raceWith(new WaitCommand(1.5))));
  }

  public static Command scoreL3(Coral coral, Elevator elevator) {
    return Commands.run(() -> elevator.setPosition(Constants.Elevator.L3), elevator)
        .raceWith(
            new WaitCommand(3)
                .andThen(
                    Commands.runEnd(
                            () -> coral.setSpeed(-0.15),
                            () -> {
                              coral.stop();
                              elevator.setPosition(Constants.Elevator.intake);
                            },
                            coral)
                        .raceWith(new WaitCommand(1.5))));
  }

  public static Command scoreL2(Coral coral, Elevator elevator) {
    return Commands.run(() -> elevator.setPosition(Constants.Elevator.L2), elevator)
        .raceWith(
            new WaitCommand(3)
                .andThen(
                    Commands.runEnd(
                            () -> coral.setSpeed(-0.15),
                            () -> {
                              coral.stop();
                              elevator.setPosition(Constants.Elevator.intake);
                            },
                            coral)
                        .raceWith(new WaitCommand(1.5))));
  }

  public static Command scoreProcessor(Algae algae, Elevator elevator) {
    return new SequentialCommandGroup(
        new InstantCommand(() -> elevator.setPosition(Constants.Elevator.processor), elevator)
            .andThen(new WaitCommand(3.0))
            .andThen(() -> algae.runAlgae(0.2)));
  }

  public static Command intakeScoreL4New(Coral coral, Elevator elevator) {
    return new SequentialCommandGroup(
        new LimitSwitchCommand(coral)
            .andThen(UtilCommands.runToSetpoint(elevator, coral, Constants.Elevator.L4))
            .andThen(new ElevatorCommand(elevator, Constants.Elevator.L4))
            .andThen(
                Commands.run(() -> coral.setSpeed(-0.60), coral)
                    .raceWith(new CoralLeft(coral))
                    .andThen(
                        () -> {
                          coral.stop();
                          elevator.setPosition(Constants.Elevator.intake);
                        })));
  }

  public static Command scoreL4Last(Coral coral, Elevator elevator) {
    return new SequentialCommandGroup(
        new LimitSwitchCommand(coral)
            .andThen(UtilCommands.runToSetpoint(elevator, coral, Constants.Elevator.L4))
            .andThen(new ElevatorCommand(elevator, Constants.Elevator.L4))
            .andThen(
                Commands.run(() -> coral.setSpeed(-0.15), coral)
                    .raceWith(new CoralLeft(coral))
                    .andThen(
                        () -> {
                          coral.stop();
                        })));
  }

  public static Command rezeroElevator(Elevator elevator) {
    return Commands.runOnce(() -> elevator.setTargetVelocity(), elevator)
        .andThen(new ElevatorLimitSwitchCommand(elevator))
        .andThen(Commands.runOnce(() -> elevator.resetEncoders(), elevator))
        .andThen(Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.intake), elevator));
  }

  public static Command goToL3(Elevator elevator) {
    return Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.L3), elevator);
  }

  public static Command getPath(String fileName) {
    try {
      // Load the path you want to follow using its name in the GUI
      PathPlannerPath path = PathPlannerPath.fromPathFile(fileName);

      // Create a path following command using AutoBuilder. This will also trigger event markers.
      return AutoBuilder.followPath(path);
    } catch (Exception e) {
      DriverStation.reportError("Big oops: " + e.getMessage(), e.getStackTrace());
      return Commands.none();
    }
  }

  public static Command autoAlignScoreL4(Elevator elevator, Coral coral, String pathString) {
    return new ParallelCommandGroup(
            getPath(pathString), runToSetpoint(elevator, coral, Constants.Elevator.L3))
        .andThen(runToSetpoint(elevator, coral, Constants.Elevator.L4))
        .andThen(new ElevatorCommand(elevator, Constants.Elevator.L4))
        .andThen(Commands.runEnd(() -> coral.setSpeed(-0.4), () -> coral.setSpeed(0), coral))
        .raceWith(new LimitSwitchCommand(coral));
  }

  public static Command autoAlignScoreL3(Elevator elevator, Coral coral, String pathString) {
    return new ParallelCommandGroup(
            getPath(pathString), runToSetpoint(elevator, coral, Constants.Elevator.L3))
        .andThen(new ElevatorCommand(elevator, Constants.Elevator.L3))
        .andThen(Commands.runEnd(() -> coral.setSpeed(-0.4), () -> coral.setSpeed(0), coral))
        .raceWith(new LimitSwitchCommand(coral));
  }

  public static Command autoAlignScoreL2(Elevator elevator, Coral coral, String pathString) {
    return new ParallelCommandGroup(
            getPath(pathString), runToSetpoint(elevator, coral, Constants.Elevator.L2))
        .andThen(new ElevatorCommand(elevator, Constants.Elevator.L2))
        .andThen(Commands.runEnd(() -> coral.setSpeed(-0.4), () -> coral.setSpeed(0), coral))
        .raceWith(new LimitSwitchCommand(coral));
  }
}
