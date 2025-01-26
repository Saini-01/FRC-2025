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
import edu.wpi.first.wpilibj.DigitalInput;
import frc.robot.Constants;

<<<<<<< Updated upstream
public class AlgaeIOSpark implements AlgaeIO{
    
=======
public class AlgaeIOSpark implements AlgaeIO {
  private final SparkBase algaeMotorLeft;
  private final SparkBase algaeMotorRight;
  private final SparkBase algaeLiftMotor;
  private final SparkClosedLoopController algaeLiftMotorController;
  private final DigitalInput limitSwitchBottom;
  private final DigitalInput limitSwitchTop;
  public AlgaeIOSpark() {
    algaeMotorLeft = new SparkMax(Constants.algaeLeft, MotorType.kBrushless);
    algaeMotorRight = new SparkMax(Constants.algaeRight, MotorType.kBrushless);
    algaeLiftMotor = new SparkMax(Constants.algaeLift, MotorType.kBrushless);
    var algaeMotorLeftConfig = new SparkMaxConfig();
    algaeMotorLeftConfig.idleMode(IdleMode.kBrake);
    algaeMotorLeftConfig.closedLoop.pidf(0.05, 0.0, 0.0, 0.0);
    var algaeMotorRightConfig = new SparkMaxConfig();
    algaeMotorRightConfig.idleMode(IdleMode.kBrake);
    algaeMotorRightConfig.closedLoop.pidf(0.05, 0.0, 0.0, 0.0);
    tryUntilOk(algaeMotorLeft, 5, () -> algaeMotorLeft.configure(algaeMotorLeftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));
    tryUntilOk(algaeMotorRight, 5, () -> algaeMotorRight.configure(algaeMotorRightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));
    var algaeLiftMotorConfig = new SparkMaxConfig();
    algaeLiftMotorConfig.idleMode(IdleMode.kBrake);
    algaeLiftMotorConfig.closedLoop.pidf(0.05, 0.0, 0.0, 0.0);
    algaeLiftMotorConfig.closedLoop.feedbackSensor(FeedbackSensor.kAlternateOrExternalEncoder);
    tryUntilOk(algaeLiftMotor, 5, () -> algaeLiftMotor.configure(algaeLiftMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));
    algaeLiftMotorController = algaeLiftMotor.getClosedLoopController();
    limitSwitchBottom = new DigitalInput(Constants.algaeLimitSwitchBottom);
    limitSwitchTop = new DigitalInput(Constants.algaeLimitSwitchTop);
  }
  @Override
  public void goTo(double setpoint) {
    var currentVal = algaeLiftMotor.getEncoder().getPosition();
    if ((currentVal < setpoint) && limitSwitchTop.get()) {
      algaeLiftMotor.stopMotor();
    } else if ((currentVal > setpoint) && limitSwitchBottom.get()) {
      algaeLiftMotor.stopMotor();
    } else {
      algaeLiftMotorController.setReference(setpoint, ControlType.kMAXMotionPositionControl);
    }
  }
  @Override
  public void runAlgae(double speed) {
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
  public void updateInputs(AlgaeIOInputs inputs) {
    inputs.position = algaeLiftMotor.getEncoder().getPosition();
  }
>>>>>>> Stashed changes
}
