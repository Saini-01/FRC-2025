package frc.robot.subsystems.intakes.algae;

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

public class AlgaeIOTalon implements AlgaeIO{
   
    private final SparkBase algaeMotorLeft;
    private final SparkBase algaeMotorRight;
    private final TalonFX algaeLiftMotor; 

    public AlgaeIOTalon(){
        algaeLiftMotor = new TalonFX(Constants.algaeLift);
        algaeMotorLeft = new SparkMax(Constants.algaeLeft, MotorType.kBrushless);
        algaeMotorRight = new SparkMax(Constants.algaeRight, MotorType.kBrushless);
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

    algaeLiftMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    algaeLiftMotorConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    algaeLiftMotorConfig.CurrentLimits.SupplyCurrentLimit = 30;
    
    algaeLiftMotor.getConfigurator().apply(algaeLiftMotorConfig);

    }

    @Override
    public void setPivot(double setpoint) {
        algaeLiftMotor.set(speed);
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
    inputs.position = algaeLiftMotor.getEncoder().getPosition();
  }
    
}
