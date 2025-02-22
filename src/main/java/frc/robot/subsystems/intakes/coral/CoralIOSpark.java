package frc.robot.subsystems.intakes.coral;

import static frc.robot.util.SparkUtil.*;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import frc.robot.Constants;

public class CoralIOSpark implements CoralIO {
  private final SparkBase inOut;
  private final WPI_TalonSRX intakeMotorL;
  private final WPI_TalonSRX intakeMotorR;
  private final SparkMaxConfig inOutConfig;

  public CoralIOSpark() {
    intakeMotorL = new WPI_TalonSRX(Constants.intakeLeft);
    intakeMotorR = new WPI_TalonSRX(Constants.intakeRight);
    inOut = new SparkMax(Constants.inOut, MotorType.kBrushless);
    inOutConfig = new SparkMaxConfig();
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
  }

  @Override
  public void setSpeed(double speed) {
    inOut.set(speed);
  }

  public void runIntake(double intakeSpeed) {
    intakeMotorL.set(intakeSpeed);
    intakeMotorR.set(-intakeSpeed);
  }

  public void stopIntake() {
    intakeMotorL.stopMotor();
    intakeMotorR.stopMotor();
  }

  @Override
  public void stopAll() {
    inOut.stopMotor();
    intakeMotorL.stopMotor();
    intakeMotorR.stopMotor();
  }
}
