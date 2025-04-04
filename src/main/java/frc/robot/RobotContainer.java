// Copyright 2021-2025 FRC 6328
// http://github.com/Mechanical-Advantage
//
// This program is free software; you can redistribute it and/or
// modify it under the terms of the GNU General Public License
// version 3 as published by the Free Software Foundation or
// available in the root directory of this project.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
// GNU General Public License for more details.

package frc.robot;

import static edu.wpi.first.units.Units.Seconds;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.units.measure.Time;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandGenericHID;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.commands.DriveCommands;
import frc.robot.commands.ElevatorCommand;
import frc.robot.commands.UtilCommands;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIONavX;
import frc.robot.subsystems.drive.ModuleIO;
import frc.robot.subsystems.drive.ModuleIOSim;
import frc.robot.subsystems.drive.ModuleIOSpark;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorIO;
import frc.robot.subsystems.elevator.ElevatorIOTalon;
import frc.robot.subsystems.intakes.algae.Algae;
import frc.robot.subsystems.intakes.algae.AlgaeIO;
import frc.robot.subsystems.intakes.algae.AlgaeIOSpark;
import frc.robot.subsystems.intakes.coral.Coral;
import frc.robot.subsystems.intakes.coral.CoralIO;
import frc.robot.subsystems.intakes.coral.CoralIOSpark;
import frc.robot.subsystems.led.led;
import frc.robot.subsystems.vision.Vision;
import frc.robot.subsystems.vision.VisionConstants;
import frc.robot.subsystems.vision.VisionIO;
import frc.robot.subsystems.vision.VisionIOPhotonVision;
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // Subsystems
  private final Drive drive;
  private final Elevator elevator;
  private final Algae algae;
  private final Coral coral;

  @SuppressWarnings("unused")
  private final Vision vision;

  private final led mled;
  // Controller
  private final CommandPS5Controller controller = new CommandPS5Controller(0);
  //   private final CommandGenericHID jimmy = new CommandGenericHID(1);
  private final CommandGenericHID james1 = new CommandGenericHID(1);
  private final CommandGenericHID james2 = new CommandGenericHID(2);

  // Dashboard inputs
  private final LoggedDashboardChooser<Command> autoChooser;

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    switch (Constants.currentMode) {
      case REAL:
        mled = new led();
        elevator = new Elevator(new ElevatorIOTalon());
        algae = new Algae(new AlgaeIOSpark());
        coral = new Coral(new CoralIOSpark());
        // Real robot, instantiate hardware IO implementations
        drive =
            new Drive(
                new GyroIONavX(),
                // new GyroIO() {},
                new ModuleIOSpark(0),
                new ModuleIOSpark(1),
                new ModuleIOSpark(2),
                new ModuleIOSpark(3));
        // new ModuleIOSim(),
        // new ModuleIOSim(),
        // new ModuleIOSim(),
        // new ModuleIOSim());

        vision =
            new Vision(
                drive::addVisionMeasurement,
                new VisionIOPhotonVision(
                    VisionConstants.camera1Name, VisionConstants.robotToCamera1));
        break;

      case SIM:
        // Sim robot, instantiate physics sim IO implementations
        mled = new led();
        elevator = new Elevator(new ElevatorIO() {});
        algae = new Algae(new AlgaeIO() {});
        coral = new Coral(new CoralIO() {});
        drive =
            new Drive(
                new GyroIO() {},
                new ModuleIOSim(),
                new ModuleIOSim(),
                new ModuleIOSim(),
                new ModuleIOSim());
        vision = new Vision(drive::addVisionMeasurement, new VisionIO() {});
        break;

      default:

        // Replayed robot, disable IO implementations
        mled = new led();

        elevator = new Elevator(new ElevatorIO() {});
        algae = new Algae(new AlgaeIO() {});
        coral = new Coral(new CoralIO() {});
        drive =
            new Drive(
                new GyroIO() {},
                new ModuleIO() {},
                new ModuleIO() {},
                new ModuleIO() {},
                new ModuleIO() {});
        vision = new Vision(drive::addVisionMeasurement, new VisionIO() {});
        break;
    }

    // Configure NamedCommands
    configureNamedCommands();

    // Set up auto routines
    autoChooser = new LoggedDashboardChooser<>("Auto Choices", AutoBuilder.buildAutoChooser());

    // Set up SysId routines
    autoChooser.addOption(
        "Drive Wheel Radius Characterization", DriveCommands.wheelRadiusCharacterization(drive));
    autoChooser.addOption(
        "Drive Simple FF Characterization", DriveCommands.feedforwardCharacterization(drive));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Forward)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Reverse)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kReverse));
    autoChooser.addOption(
        "Drive SysId (Dynamic Forward)", drive.sysIdDynamic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Dynamic Reverse)", drive.sysIdDynamic(SysIdRoutine.Direction.kReverse));

    // Configure the button bindings
    configureButtonBindings();
  }

  public void configureNamedCommands() {
    NamedCommands.registerCommand("intakeWithStop", UtilCommands.intakeCoralAuto(coral));
    NamedCommands.registerCommand("scoreL2", UtilCommands.scoreL2(coral, elevator));
    NamedCommands.registerCommand("scoreL3", UtilCommands.scoreL3(coral, elevator));
    NamedCommands.registerCommand("scoreL4New", UtilCommands.intakeScoreL4New(coral, elevator));
    NamedCommands.registerCommand("scoreL4", UtilCommands.scoreL4(coral, elevator));
    NamedCommands.registerCommand("goToL3", UtilCommands.goToL3(elevator));
    NamedCommands.registerCommand(
        "movetoL4", Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.L4)));
    NamedCommands.registerCommand("scoreL4Last", UtilCommands.scoreL4Last(coral, elevator));
  }

  public static Command getRunToSetpoint(Elevator elevator, Coral coral, double setpoint) {
    // if (UtilCommands.getLimitToggleState()) {
    //   return UtilCommands.runToSetpoint(elevator, coral, setpoint);
    // } else {
    //   return UtilCommands.runToSetpointnoLimitSwitch(elevator, setpoint);
    // }
    return UtilCommands.runToSetpoint(elevator, coral, setpoint);
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    // Default command, normal field-relative drive
    drive.setDefaultCommand(
        DriveCommands.joystickDrive(
            drive,
            () -> -controller.getLeftY(),
            () -> -controller.getLeftX(),
            () -> -controller.getRightX()));

    // algae.setDefaultCommand(new InstantCommand(() -> algae.setPosition(36.6), algae));
    // // // Lock to 0° when triangle button is held

    // elevator.setDefaultCommand(
    //     Commands.run(() -> elevator.setPosition(Constants.Elevator.intake), elevator));

    controller
        .triangle()
        .whileTrue(
            DriveCommands.joystickDriveAtAngle(
                drive,
                () -> controller.getLeftY(),
                () -> controller.getLeftX(),
                () -> Rotation2d.kZero));

    // // Switch to X pattern when cross is pressed
    controller.cross().onTrue(Commands.runOnce(drive::stopWithX, drive));

    controller.touchpad().onTrue(Commands.runOnce(elevator::resetEncoders, elevator));

    // // Reset gyro to 0° when circle button is pressed

    controller
        .circle()
        .onTrue(
            Commands.runOnce(
                    () ->
                        drive.setPose(
                            new Pose2d(drive.getPose().getTranslation(), Rotation2d.kZero)),
                    drive)
                .ignoringDisable(true));
    // // Manually bring elevator up
    // controller.povUp().whileTrue(Commands.runEnd(() -> elevator., () -> , elevator));
    // // Manually bring elevator down
    // controller.povDown().whileTrue(UtilCommands.runDown(elevator));

    // Manually pivot algae down
    controller
        .L1()
        .whileTrue(
            Commands.runEnd(() -> algae.setPivotSpeed(0.15), () -> algae.stopPivot(), algae));

    // Manually pivot algae up
    controller
        .R1()
        .whileTrue(
            Commands.runEnd(() -> algae.setPivotSpeed(-0.15), () -> algae.stopPivot(), algae));

    controller
        .R2()
        .onTrue(new InstantCommand(() -> drive.setSlowSpeed(true)))
        .onFalse(new InstantCommand(() -> drive.setSlowSpeed(false)));

    james1.button(10).whileTrue(UtilCommands.getPath("AutoBuilder AB - Reef A"));
    james2.button(22).whileTrue(UtilCommands.getPath("AutoBuilder AB - Reef B"));
    james1.button(11).whileTrue(UtilCommands.getPath("AutoBuilder CD - Reef C"));
    james1.button(17).whileTrue(UtilCommands.getPath("AutoBuilder CD - Reef D"));
    james1.button(4).whileTrue(UtilCommands.getPath("AutoBuilder EF - Reef E"));
    james1.button(21).whileTrue(UtilCommands.getPath("AutoBuilder EF - Reef F"));
    james1.button(14).whileTrue(UtilCommands.getPath("AutoBuilder GH - Reef G"));
    james1.button(18).whileTrue(UtilCommands.getPath("AutoBuilder GH - Reef H"));
    james2.button(20).whileTrue(UtilCommands.getPath("AutoBuilder IJ - Reef I"));
    james2.button(2).whileTrue(UtilCommands.getPath("AutoBuilder IJ - Reef J"));
    james2.button(13).whileTrue(UtilCommands.getPath("AutoBuilder KL - Reef K"));
    james1.button(5).whileTrue(UtilCommands.getPath("AutoBuilder KL - Reef L"));

    james1.button(20).whileTrue(drive.goToPosAlliance(Constants.Poses.LCS));
    james2.button(10).whileTrue(drive.goToPosAlliance(Constants.Poses.RCS));
    // james.button(14).whileTrue(drive.goToPosAlliance(Constants.Poses.processor));

    james1.button(13).onTrue(Commands.runOnce(() -> UtilCommands.toggleOverrideLimitSwitch()));

    james2
        .button(14)
        .whileTrue(
            Commands.runEnd(() -> algae.runAlgae(0.5), () -> algae.stop())
                .andThen(() -> mled.runPattern(LEDPattern.solid(Color.kBlue))));

    james2
        .button(15)
        .whileTrue(
            Commands.runEnd(() -> algae.reverseAlgae(0.2), () -> algae.stop())
                .andThen(
                    () ->
                        mled.runPattern(
                            LEDPattern.solid(Color.kBlue).blink(Time.ofBaseUnits(0.5, Seconds)))));
    james2.button(15).and(james2.button(1)).whileTrue(getAutonomousCommand());

    // james
    //     .button(17)
    //     .whileTrue(Commands.runEnd(() -> algae.setPivotSpeed(0.3), () -> algae.stopPivot(),
    // algae));

    // james
    //     .button(18)
    //     .whileTrue(
    //         Commands.runEnd(() -> algae.setPivotSpeed(-0.3), () -> algae.stopPivot(), algae));

    james1
        .button(15)
        .whileTrue(Commands.runEnd(() -> coral.setSpeed(0.15), () -> coral.setSpeed(0), coral));

    james2
        .button(18)
        .whileTrue(Commands.runEnd(() -> coral.setSpeed(-0.45), () -> coral.setSpeed(0), coral));

    james1
        .button(16)
        .whileTrue(
            UtilCommands.intakeCoral(coral)
                .alongWith(
                    mled.runPattern(
                        LEDPattern.solid(Color.kWhite).blink(Time.ofBaseUnits(0.5, Seconds)))));

    james2
        .button(17)
        .whileTrue(
            Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.intake), elevator))
        .onTrue(mled.runDefaultPattern());

    james1
        .button(7)
        .whileTrue(
            Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.processor), elevator))
        .onTrue(mled.runPattern(LEDPattern.solid(Color.kGreen).blink(Seconds.of(0.45))));

    james1
        .button(9)
        .whileTrue(getRunToSetpoint(elevator, coral, Constants.Elevator.L2))
        .onTrue(
            mled.runElevatorPattern(
                    () -> elevator.getPosition() / Constants.Elevator.L2, Color.kYellow)
                .andThen(new ElevatorCommand(elevator, Constants.Elevator.L2))
                .andThen(mled.runPattern(LEDPattern.solid(Color.kYellow).blink(Seconds.of(0.45)))));

    james2
        .button(4)
        .whileTrue(
            Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.algae1), elevator))
        .onTrue(
            mled.runElevatorPattern(
                    () -> elevator.getPosition() / Constants.Elevator.algae1, Color.kGreen)
                .andThen(new ElevatorCommand(elevator, Constants.Elevator.algae1))
                .andThen(mled.runPattern(LEDPattern.solid(Color.kGreen).blink(Seconds.of(0.45)))));

    james1
        .button(19)
        .whileTrue(getRunToSetpoint(elevator, coral, Constants.Elevator.L3))
        .onTrue(
            mled.runElevatorPattern(
                    () -> elevator.getPosition() / Constants.Elevator.L3, Color.kOrange)
                .andThen(new ElevatorCommand(elevator, Constants.Elevator.L3))
                .andThen(mled.runPattern(LEDPattern.solid(Color.kOrange).blink(Seconds.of(0.45)))));

    james1
        .button(22)
        .whileTrue(
            Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.algae2), elevator))
        .onTrue(
            mled.runElevatorPattern(
                    () -> elevator.getPosition() / Constants.Elevator.algae2, Color.kGreen)
                .andThen(new ElevatorCommand(elevator, Constants.Elevator.algae2))
                .andThen(
                    mled.runPattern(LEDPattern.solid(mled.getColor()).blink(Seconds.of(0.45)))));

    //
    james1
        .button(8)
        .whileTrue(getRunToSetpoint(elevator, coral, Constants.Elevator.L4))
        .onTrue(
            mled.runElevatorPattern(
                    () -> elevator.getPosition() / Constants.Elevator.L4, Color.kRed)
                .andThen(new ElevatorCommand(elevator, Constants.Elevator.L4))
                .andThen(
                    mled.runPattern(LEDPattern.solid(mled.getColor()).blink(Seconds.of(0.45)))));

    // james1
    //     .button(10)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder AB - Reef A"));
    // james2
    //     .button(22)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder AB - Reef B"));
    // james1
    //     .button(11)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder CD - Reef C"));
    // james1
    //     .button(17)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder CD - Reef D"));
    // james1
    //     .button(4)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder EF - Reef E"));
    // james1
    //     .button(21)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder EF - Reef F"));
    // james1
    //     .button(14)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder GH - Reef G"));
    // james1
    //     .button(18)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder GH - Reef H"));
    // james2
    //     .button(20)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder IJ - Reef I"));
    // james2
    //     .button(2)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder IJ - Reef J"));
    // james2
    //     .button(13)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder KL - Reef K"));
    // james1
    //     .button(5)
    //     .and(james1.button(9))
    //     .whileTrue(UtilCommands.autoAlignScoreL2(elevator, coral, "AutoBuilder KL - Reef L"));

    // james1
    //     .button(10)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder AB - Reef A"));
    // james2
    //     .button(22)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder AB - Reef B"));
    // james1
    //     .button(11)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder CD - Reef C"));
    // james1
    //     .button(17)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder CD - Reef D"));
    // james1
    //     .button(4)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder EF - Reef E"));
    // james1
    //     .button(21)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder EF - Reef F"));
    // james1
    //     .button(14)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder GH - Reef G"));
    // james1
    //     .button(18)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder GH - Reef H"));
    // james2
    //     .button(20)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder IJ - Reef I"));
    // james2
    //     .button(2)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder IJ - Reef J"));
    // james2
    //     .button(13)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder KL - Reef K"));
    // james1
    //     .button(5)
    //     .and(james1.button(19))
    //     .whileTrue(UtilCommands.autoAlignScoreL3(elevator, coral, "AutoBuilder KL - Reef L"));

    // james1
    //     .button(10)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder AB - Reef A"));
    // james2
    //     .button(22)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder AB - Reef B"));
    // james1
    //     .button(11)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder CD - Reef C"));
    // james1
    //     .button(17)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder CD - Reef D"));
    // james1
    //     .button(4)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder EF - Reef E"));
    // james1
    //     .button(21)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder EF - Reef F"));
    // james1
    //     .button(14)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder GH - Reef G"));
    // james1
    //     .button(18)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder GH - Reef H"));
    // james2
    //     .button(20)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder IJ - Reef I"));
    // james2
    //     .button(2)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder IJ - Reef J"));
    // james2
    //     .button(13)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder KL - Reef K"));
    // james1
    //     .button(5)
    //     .and(james1.button(18))
    //     .whileTrue(UtilCommands.autoAlignScoreL4(elevator, coral, "AutoBuilder KL - Reef L"));

    // // Bring arms up
    // controller
    //     .options()
    //     .whileTrue(Commands.runEnd(() -> algae.setPosition(36.6), () -> algae.stopPivot(),
    // algae));
    // // Bring arms down
    // controller
    //     .share()
    //     .whileTrue(Commands.runEnd(() -> algae.setPosition(16.9), () -> algae.stopPivot(),
    // algae));

    // jimmy
    // .button(14)
    // .whileTrue(
    //     Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.intake), elevator));

    // // Intake the coral
    // jimmy
    //     .button(20)
    //     .whileTrue(
    //         Commands.runEnd(() -> coral.setSpeed(-0.4), () -> coral.setSpeed(0), coral)
    //             .alongWith(mled.runPattern(LEDPattern.solid(Color.kGreen))));

    // // Outtake the coral
    // jimmy
    //     .button(21)
    //     .whileTrue(
    //         Commands.runEnd(() -> coral.setSpeed(0.3), () -> coral.setSpeed(0), coral)
    //             .alongWith(mled.runPattern(LEDPattern.solid(Color.kRed))));

    // // Intake the coral with higher speed and score L1
    // jimmy
    //     .button(8)
    //     .whileTrue(Commands.runEnd(() -> coral.setSpeed(-0.6), () -> coral.setSpeed(0), coral));

    // // Score L2
    // jimmy
    //     .button(22)
    //     .whileTrue(
    //         UtilCommands.runToSetpoint(elevator, coral, Constants.Elevator.L2)
    //             .alongWith(
    //                 mled.runPattern(
    //                     LEDPattern.progressMaskLayer(
    //                         () -> elevator.getPosition() / Constants.Elevator.L2)))
    //             .andThen(mled.runPattern(LEDPattern.solid(Color.kRed).blink(Seconds.of(0.45)))))
    //     .whileFalse(
    //         Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.intake), elevator));

    // // Score L3
    // jimmy
    //     .button(13)
    //     .whileTrue(
    //         UtilCommands.runToSetpoint(elevator, coral, Constants.Elevator.L3)
    //             .alongWith(
    //                 mled.runPattern(
    //                     LEDPattern.progressMaskLayer(
    //                         () -> elevator.getPosition() / Constants.Elevator.L3)))
    //             .andThen(mled.runPattern(LEDPattern.solid(Color.kRed).blink(Seconds.of(0.45)))))
    //     .whileFalse(
    //         Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.intake), elevator));

    // // Score L4
    // jimmy
    //     .button(16)
    //     .whileTrue(
    //         UtilCommands.runToSetpoint(elevator, coral, Constants.Elevator.L4)
    //             .alongWith(
    //                 mled.runPattern(
    //                         LEDPattern.progressMaskLayer(
    //                             () -> elevator.getPosition() / Constants.Elevator.L4))
    //                     .andThen(
    //
    // mled.runPattern(LEDPattern.solid(Color.kRed).blink(Seconds.of(0.45))))))
    //     .whileFalse(
    //         Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.intake), elevator));

    // // Score processor
    // jimmy
    //     .button(12)
    //     .whileTrue(
    //         Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.processor),
    // elevator));
    // // Go to Algae Level 2
    // jimmy
    //     .button(18)
    //     .whileTrue(
    //         Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.algae2), elevator));
    // // Go to Algae Level 1
    // jimmy
    //     .button(15)
    //     .whileTrue(
    //         Commands.runOnce(() -> elevator.setPosition(Constants.Elevator.algae1), elevator));
    // // Intake Algae
    // jimmy
    //     .button(1)
    //     .whileTrue(Commands.runEnd(() -> algae.runAlgae(0.5), () -> algae.stop(), algae));
    // // Outtake Algae
    // jimmy
    //     .button(2)
    //     .whileTrue(Commands.runEnd(() -> algae.reverseAlgae(0.5), () -> algae.stop(), algae));

    // // Auto intake Coral
    // jimmy
    //     .button(3)
    //     .whileTrue(
    //         UtilCommands.intakeCoral(coral)
    //             .alongWith(
    //
    // mled.runPattern(LEDPattern.solid(Color.kGreenYellow).blink(Seconds.of(0.45)))));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    if (autoChooser.get() == null) {
      return new Command() {};
    } else {
      return autoChooser.get();
    }
  }
}
