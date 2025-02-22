package frc.robot.subsystems.intakes.coral;

import static frc.robot.util.SparkUtil.*;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import frc.robot.Constants;

public class CoralIOSpark implements CoralIO {
  private final SparkBase inOut;
  // private final SparkBase intakeMotorLB;
  // private final SparkBase intakeMotorRB;
  // private final SparkBase intakeMotorLF;
  // private final SparkBase intakeMotorRF;
  private final SparkMaxConfig inOutConfig;
  // private final SparkMaxConfig intakeMotorLBConfig;
  // private final SparkMaxConfig intakeMotorRBConfig;
  // private final SparkMaxConfig intakeMotorLFConfig;
  // private final SparkMaxConfig intakeMotorRFConfig;

  public CoralIOSpark() {
    // intakeMotorLB = new SparkMax(Constants.intakeLeft1, MotorType.kBrushless);
    // intakeMotorRB = new SparkMax(Constants.intakeRight1, MotorType.kBrushless);
    // intakeMotorLF = new SparkMax(Constants.intakeLeft2, MotorType.kBrushless);
    // intakeMotorRF = new SparkMax(Constants.intakeRight2, MotorType.kBrushless);
    inOut = new SparkMax(Constants.inOut, MotorType.kBrushless);
    inOutConfig = new SparkMaxConfig();
    // intakeMotorLBConfig = new SparkMaxConfig();
    // intakeMotorLBConfig.idleMode(IdleMode.kBrake);
    // intakeMotorRBConfig = new SparkMaxConfig();
    // intakeMotorRBConfig.idleMode(IdleMode.kBrake);
    // intakeMotorLFConfig = new SparkMaxConfig();
    // intakeMotorLFConfig.follow(intakeMotorLB).idleMode(IdleMode.kCoast);
    // intakeMotorRFConfig = new SparkMaxConfig();
    // intakeMotorRFConfig.follow(intakeMotorRB).idleMode(IdleMode.kCoast);

    // tryUntilOk(
    //     intakeMotorRF,
    //     5,
    //     () ->
    //         intakeMotorRF.configure(
    //             intakeMotorRFConfig,
    //             ResetMode.kResetSafeParameters,
    //             PersistMode.kPersistParameters));

    // tryUntilOk(
    //     intakeMotorLF,
    //     5,
    //     () ->
    //         intakeMotorLF.configure(
    //             intakeMotorLFConfig,
    //             ResetMode.kResetSafeParameters,
    //             PersistMode.kPersistParameters));

    // tryUntilOk(
    //     intakeMotorRB,
    //     5,
    //     () ->
    //         intakeMotorRB.configure(
    //             intakeMotorRBConfig,
    //             ResetMode.kResetSafeParameters,
    //             PersistMode.kPersistParameters));

    // tryUntilOk(
    //     intakeMotorLB,
    //     5,
    //     () ->
    //         intakeMotorLB.configure(
    //             intakeMotorLBConfig,
    //             ResetMode.kResetSafeParameters,
    //             PersistMode.kPersistParameters));

    tryUntilOk(
        inOut,
        5,
        () ->
            inOut.configure(
                inOutConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));
  }

  @Override
  public void updateInputs(CoralIOInputs inputs) {
    inputs.speed = Math.abs(inOut.getEncoder().getVelocity());
    // inputs.intakeSpeed = Math.abs(intakeMotorLB.getEncoder().getVelocity());
  }

  @Override
  public void setSpeed(double speed) {
    inOut.set(speed);
  }

  // public void runIntake(double intakeSpeed) {
  //   intakeMotorLB.set(intakeSpeed);
  //   intakeMotorRB.set(-intakeSpeed);
  // }

  // public void stopIntake() {
  //   intakeMotorLB.stopMotor();
  //   intakeMotorLF.stopMotor();
  //   intakeMotorRB.stopMotor();
  //   intakeMotorRF.stopMotor();
  // }

  @Override
  public void stopAll() {
    inOut.stopMotor();
    // intakeMotorLB.stopMotor();
    // intakeMotorLF.stopMotor();
    // intakeMotorRB.stopMotor();
    // intakeMotorRF.stopMotor();
  }
}
