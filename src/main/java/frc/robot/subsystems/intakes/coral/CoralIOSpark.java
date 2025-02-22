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
  private final SparkMaxConfig inOutConfig;

  public CoralIOSpark() {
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

  @Override
  public void stopAll() {
    inOut.stopMotor();
  }
}
