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
import edu.wpi.first.wpilibj.DigitalInput;
import frc.robot.Constants;

public class ElevatorIOSpark implements ElevatorIO {
  private final SparkBase elevatorMotorLeft;
  private final SparkBase elevatorMotorRight;
  private final SparkClosedLoopController elevatorMotorLeftController;
  private final DigitalInput limitSwitchBottom;
  private final DigitalInput limitSwitchTop;

  public ElevatorIOSpark() {
    elevatorMotorLeft = new SparkMax(Constants.elevatorLeft, MotorType.kBrushless);
    elevatorMotorRight = new SparkMax(Constants.elevatorRight, MotorType.kBrushless);

    var elevatorMotorLeftConfig = new SparkMaxConfig();
    elevatorMotorLeftConfig.idleMode(IdleMode.kBrake);
    elevatorMotorLeftConfig.closedLoop.pidf(0.05, 0.0, 0.0, 0.0);
    elevatorMotorLeftConfig.closedLoop.feedbackSensor(FeedbackSensor.kAlternateOrExternalEncoder);

    tryUntilOk(
        elevatorMotorLeft,
        5,
        () ->
            elevatorMotorLeft.configure(
                elevatorMotorLeftConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));

    var elevatorMotorRightConfig = new SparkMaxConfig();
    elevatorMotorRightConfig.follow(elevatorMotorLeft);
    elevatorMotorRightConfig.idleMode(IdleMode.kBrake);
    elevatorMotorRightConfig.closedLoop.pidf(0.05, 0.0, 0.0, 0.0);

    tryUntilOk(
        elevatorMotorRight,
        5,
        () ->
            elevatorMotorRight.configure(
                elevatorMotorRightConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));

    elevatorMotorLeftController = elevatorMotorLeft.getClosedLoopController();

    limitSwitchBottom = new DigitalInput(Constants.limitSwitchBottom);
    limitSwitchTop = new DigitalInput(Constants.limitSwitchTop);
  }

  public void goTo(double setpoint) {
    var currentVal = elevatorMotorLeft.getEncoder().getPosition();
    if ((currentVal < setpoint) && limitSwitchTop.get()) {
      // trying to go up but already hit top limit switch, do nothing
      elevatorMotorLeft.stopMotor();
      elevatorMotorRight.stopMotor();
    } else if ((currentVal > setpoint) && limitSwitchBottom.get()) {
      // trying to go down but already hit lower limit switch, do nothing
      elevatorMotorLeft.stopMotor();
      elevatorMotorRight.stopMotor();
    } else {
      elevatorMotorLeftController.setReference(setpoint, ControlType.kMAXMotionPositionControl);
    }
  }

  public void stop() {
    elevatorMotorLeft.stopMotor();
    elevatorMotorRight.stopMotor();
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    inputs.position = elevatorMotorLeft.getEncoder().getPosition();
  }
}
