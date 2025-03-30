package frc.robot.subsystems.intakes.algae;

import static frc.robot.util.SparkUtil.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import frc.robot.Constants;

public class AlgaeIOSpark implements AlgaeIO {
  private final SparkBase algaeMotorLeft;
  private final SparkBase algaeMotorRight;
  private final TalonFX algaeLiftMotor;
  // private final SparkClosedLoopController algaeLiftMotorController;

  public AlgaeIOSpark() {
    algaeMotorLeft = new SparkMax(Constants.algaeLeft, MotorType.kBrushless);
    algaeMotorRight = new SparkMax(Constants.algaeRight, MotorType.kBrushless);
    algaeLiftMotor = new TalonFX(Constants.algaeLift);
    var algaeMotorLeftConfig = new SparkMaxConfig();
    algaeMotorLeftConfig.idleMode(IdleMode.kBrake).smartCurrentLimit(30);
    var algaeMotorRightConfig = new SparkMaxConfig();
    algaeMotorRightConfig.idleMode(IdleMode.kBrake).smartCurrentLimit(30);

    tryUntilOk(
        algaeMotorLeft,
        5,
        () ->
            algaeMotorLeft.configure(
                algaeMotorLeftConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));
    tryUntilOk(
        algaeMotorRight,
        5,
        () ->
            algaeMotorRight.configure(
                algaeMotorRightConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters));

    var algaeLiftMotorConfig = new TalonFXConfiguration();
    algaeLiftMotorConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    algaeLiftMotorConfig.CurrentLimits.SupplyCurrentLimit = 40;
    algaeLiftMotorConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    algaeLiftMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    // var algaeLiftMotorConfig = new SparkMaxConfig();
    // algaeLiftMotorConfig.idleMode(IdleMode.kBrake);
    // algaeLiftMotorConfig.smartCurrentLimit(40);
    // algaeLiftMotorConfig.closedLoop.pid(0.05, 0.0, 0.0005);
    // algaeLiftMotorConfig.closedLoop.feedbackSensor(FeedbackSensor.kAbsoluteEncoder);
    // tryUntilOk(
    //     algaeLiftMotor,
    //     5,
    //     () ->
    //         algaeLiftMotor.configure(
    //             algaeLiftMotorConfig,
    //             ResetMode.kResetSafeParameters,
    //             PersistMode.kPersistParameters));
    // algaeLiftMotorController = algaeLiftMotor.getClosedLoopController();
  }

  @Override
  public void setPivot(double setpoint) {
    // algaeLiftMotorController.setReference(setpoint, ControlType.kPosition);
  }

  @Override
  public void setPivotSpeed(double speed) {
    algaeLiftMotor.set(speed);
  }

  @Override
  public void runIntake(double speed) {
    algaeMotorLeft.set(speed);
    algaeMotorRight.set(-speed);
  }

  @Override
  public void stop() {
    algaeMotorLeft.stopMotor();
    algaeMotorRight.stopMotor();
    algaeLiftMotor.stopMotor();
  }

  @Override
  public void stopIntake() {
    algaeMotorLeft.stopMotor();
    algaeMotorRight.stopMotor();
  }

  @Override
  public void stopPivot() {
    algaeLiftMotor.stopMotor();
  }

  @Override
  public void updateInputs(AlgaeIOInputs inputs) {
    inputs.position = algaeLiftMotor.getPosition().getValueAsDouble();
  }
}
