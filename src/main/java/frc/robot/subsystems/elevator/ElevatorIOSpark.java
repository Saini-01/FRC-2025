package frc.robot.subsystems.elevator;

import static frc.robot.util.SparkUtil.*;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import frc.robot.Constants;

public class ElevatorIOSpark implements ElevatorIO {
  private final SparkBase elevatorMotorLeft;
  private final SparkBase elevatorMotorRight;
  private final SparkClosedLoopController elevatorMotorLeftController;
  // private final DigitalInput limitSwitchBottom;
  // private final DigitalInput limitSwitchTop;

  public ElevatorIOSpark() {
    // Create both SparkMax motor controllers
    elevatorMotorLeft = new SparkMax(Constants.elevatorLeft, MotorType.kBrushless);
    elevatorMotorRight = new SparkMax(Constants.elevatorRight, MotorType.kBrushless);

    // Config for left elevator motor controller
    var elevatorMotorLeftConfig = new SparkMaxConfig();
    elevatorMotorLeftConfig.idleMode(IdleMode.kBrake);
    elevatorMotorLeftConfig.closedLoop.pid(0.025, 0.0, 0.005);
    elevatorMotorLeftConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder);

    // Safely apply config to motor controller
    tryUntilOk(
        elevatorMotorLeft,
        5,
        () ->
            elevatorMotorLeft.configure(
                elevatorMotorLeftConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));

    // Config for right elevator motor controller
    var elevatorMotorRightConfig = new SparkMaxConfig();
    elevatorMotorRightConfig.follow(elevatorMotorLeft, true);
    elevatorMotorRightConfig.idleMode(IdleMode.kBrake);

    // Safely apply config to motor controller
    tryUntilOk(
        elevatorMotorRight,
        5,
        () ->
            elevatorMotorRight.configure(
                elevatorMotorRightConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));

    // Get PID controller for only left motor controller as right motor controller blindly mimics
    // left motor controller
    elevatorMotorLeftController = elevatorMotorLeft.getClosedLoopController();

    // Initialize limit switches
    // limitSwitchBottom = new DigitalInput(Constants.limitSwitchBottom);
    // limitSwitchTop = new DigitalInput(Constants.limitSwitchTop);
  }

  public void goUp() {
    elevatorMotorLeft.set(0.2);
    elevatorMotorRight.set(-0.2);
  }

  public void goDown() {
    elevatorMotorLeft.set(-0.2);
    elevatorMotorRight.set(0.2);
  }

  public void goTo(double setpoint) {
    // var currentVal = elevatorMotorLeft.getEncoder().getPosition();
    // if ((currentVal < setpoint)) {
    //   // if ((currentVal < setpoint) && limitSwitchTop.get()) {
    //   // trying to go up but already hit top limit switch, do nothing
    //   elevatorMotorLeft.stopMotor();
    //   elevatorMotorRight.stopMotor();
    // } else if ((currentVal > setpoint)) {
    //   // } else if ((currentVal > setpoint) && limitSwitchBottom.get()) {
    //   // trying to go down but already hit lower limit switch, do nothing
    //   elevatorMotorLeft.stopMotor();
    //   elevatorMotorRight.stopMotor();
    // } else {
    // Go to setpoint using PID
    elevatorMotorLeftController.setReference(setpoint, ControlType.kPosition);
    // }
  }

  public void stop() {
    // Stop motors
    elevatorMotorLeft.stopMotor();
    elevatorMotorRight.stopMotor();
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    inputs.position = elevatorMotorLeft.getEncoder().getPosition();
  }

  @Override
  public void resetEncoder() {
    elevatorMotorLeft.getEncoder().setPosition(0);
    elevatorMotorRight.getEncoder().setPosition(0);
  }
}
