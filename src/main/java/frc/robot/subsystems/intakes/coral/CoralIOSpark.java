package frc.robot.subsystems.intakes.coral;

import static frc.robot.util.SparkUtil.*;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import frc.robot.Constants;

public class CoralIOSpark implements CoralIO {
  private final SparkBase motorLeft;
  private final SparkBase motorRight;

  public CoralIOSpark() {
    motorLeft = new SparkMax(Constants.coralLeft, MotorType.kBrushless);
    motorRight = new SparkMax(Constants.coralRight, MotorType.kBrushless);

    // config the left motor
    var motorLeftConfig = new SparkMaxConfig();
    motorLeftConfig.idleMode(IdleMode.kBrake);

    tryUntilOk(
        motorLeft,
        5,
        () ->
            motorLeft.configure(
                motorLeftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));

    // config the right motor
    var motorRightConfig = new SparkMaxConfig();
    motorRightConfig.idleMode(IdleMode.kBrake);

    tryUntilOk(
        motorRight,
        5,
        () ->
            motorRight.configure(
                motorRightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));
  }

  @Override
  public void updateInputs(CoralIOInputs inputs) {
    inputs.speed = Math.abs(motorLeft.getEncoder().getVelocity());
  }

  @Override
  public void setSpeed(double speed) {
    motorLeft.set(speed);
    motorLeft.set(-speed);
  }

  @Override
  public void stopAll() {
    motorLeft.stopMotor();
    motorRight.stopMotor();
  }
}
