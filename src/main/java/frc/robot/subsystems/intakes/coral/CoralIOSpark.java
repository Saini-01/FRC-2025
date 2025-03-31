package frc.robot.subsystems.intakes.coral;

import static frc.robot.util.SparkUtil.*;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.DigitalInput;
import frc.robot.Constants;

public class CoralIOSpark implements CoralIO {
  private final SparkBase inOut;
  private final SparkMaxConfig inOutConfig;
  private final DigitalInput limitSwitch;
  private final DigitalInput limitSwitch1;

  private final SparkClosedLoopController coralPID;

  public CoralIOSpark() {

    limitSwitch = new DigitalInput(7);
    limitSwitch1 = new DigitalInput(5);
    inOut = new SparkMax(Constants.inOut, MotorType.kBrushless);
    inOutConfig = new SparkMaxConfig();
    inOutConfig.closedLoop.pid(0.5, 0, 0);
    inOutConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder);

    tryUntilOk(
        inOut,
        5,
        () ->
            inOut.configure(
                inOutConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));

    coralPID = inOut.getClosedLoopController();
  }

  @Override
  public void updateInputs(CoralIOInputs inputs) {
    inputs.speed = Math.abs(inOut.getEncoder().getVelocity());
    inputs.hitLimitSwitch = (!limitSwitch.get()) || (!limitSwitch1.get());
    inputs.position = inOut.getEncoder().getPosition();
  }

  @Override
  public void setSpeed(double speed) {
    inOut.set(speed);
  }

  @Override
  public void stopAll() {
    inOut.stopMotor();
  }

  public double getPos() {
    return inOut.getEncoder().getPosition();
  }

  public boolean getLimitState() {
    return (!limitSwitch.get()) || (!limitSwitch1.get());
  }

  public void limitCoral() {
    runTo(Constants.limitSwitchValue);
  }

  public void resetEncoder() {
    inOut.getEncoder().setPosition(0.0);
  }

  public void runTo(double reference) {
    coralPID.setReference(reference, ControlType.kPosition);
  }

  public double getCounts() {
    return inOut.getEncoder().getPosition();
  }
}
