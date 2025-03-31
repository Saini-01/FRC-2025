package frc.robot.subsystems.elevator;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVelocityVoltage;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj.DigitalInput;
import frc.robot.Constants;

public class ElevatorIOTalon implements ElevatorIO {

  private final TalonFX elevatorMotorLeft;
  private final TalonFX elevatorMotorRight;
  private final DigitalInput limitSwitch;

  public ElevatorIOTalon() {
    elevatorMotorLeft = new TalonFX(Constants.Elevator.elevatorLeft);
    elevatorMotorRight = new TalonFX(Constants.Elevator.elevatorRight);

    limitSwitch = new DigitalInput(0);

    var elevatorMotorLeftConfig = new TalonFXConfiguration();

    elevatorMotorLeftConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    elevatorMotorLeftConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    elevatorMotorLeftConfig.CurrentLimits.SupplyCurrentLimit = 40;

    var slot0Configs = elevatorMotorLeftConfig.Slot0;
    // Tune constants
    slot0Configs.kS = 0.5; // Add 0.25 V output to overcome static friction
    slot0Configs.kV = 0.15; // A velocity target of 1 rps results in 0.12 V output
    slot0Configs.kA = 0.01; // An acceleration of 1 rps/s requires 0.01 V output
    slot0Configs.kP = 4.8; // A position error of 2.5 rotations results in 12 V output
    slot0Configs.kI = 0; // no output for integrated error
    slot0Configs.kD = 0.1; // A velocity error of 1 rps results in 0.1 V output

    var motionMagicConfigs = elevatorMotorLeftConfig.MotionMagic;
    motionMagicConfigs.MotionMagicCruiseVelocity = 175; // Target cruise velocity of 80 rps
    motionMagicConfigs.MotionMagicAcceleration =
        180; // Target acceleration of 160 rps/s (0.5 seconds)
    motionMagicConfigs.MotionMagicJerk = 1600; // Target jerk of 1600 rps/s/s (0.1 seconds)

    elevatorMotorLeft.getConfigurator().apply(elevatorMotorLeftConfig);

    var elevatorMotorRightConfig = new TalonFXConfiguration();
    elevatorMotorRightConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    elevatorMotorRightConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    elevatorMotorRightConfig.CurrentLimits.SupplyCurrentLimit = 40;

    elevatorMotorRight.getConfigurator().apply(elevatorMotorRightConfig);
    elevatorMotorRight.setControl(new Follower(elevatorMotorLeft.getDeviceID(), true));
  }

  public void goUp() {
    elevatorMotorLeft.set(0.1);
  }

  public void goDown() {
    elevatorMotorLeft.set(-0.1);
  }

  public void setTargetPosition(double mSetpoint) {
    final MotionMagicVoltage m_request = new MotionMagicVoltage(0.0);
    elevatorMotorLeft.setControl(m_request.withPosition(mSetpoint));
  }

  public void setTargetVelocity() {
    final MotionMagicVelocityVoltage m_request = new MotionMagicVelocityVoltage(-0.1);
    elevatorMotorLeft.setControl(m_request);
  }

  public boolean getLimitState() {
    return !limitSwitch.get();
  }

  public void applyVoltage(double volts) {
    elevatorMotorLeft.setVoltage(volts);
  }

  public void stop() {
    elevatorMotorLeft.stopMotor();
  }

  public double getPosition() {
    return elevatorMotorLeft.getPosition().getValueAsDouble();
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    inputs.position = elevatorMotorLeft.getPosition().getValueAsDouble();
    inputs.volts = elevatorMotorLeft.getMotorVoltage().getValueAsDouble();
    inputs.velocity = elevatorMotorLeft.getVelocity().getValueAsDouble();
  }

  public void resetEncoder() {
    elevatorMotorLeft.setPosition(0);
    elevatorMotorRight.setPosition(0);
  }
}
