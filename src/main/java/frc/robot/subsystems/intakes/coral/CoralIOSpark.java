package frc.robot.subsystems.intakes.coral;

import static frc.robot.util.SparkUtil.*;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import frc.robot.Constants;

public class CoralIOSpark implements CoralIO {
    private final SparkBase motorLeft;
    private final SparkBase motorRight;
    private final SparkClosedLoopController motorController; // applied to the left motor as the right motor follows the left

    private boolean m_direction;

    public CoralIOSpark() {
        motorLeft = new SparkMax(Constants.coralLeft, MotorType.kBrushless);
        motorRight = new SparkMax(Constants.coralRight, MotorType.kBrushless);

        m_direction = true; // set to out by default

        // config the left motor
        var motorLeftConfig = new SparkMaxConfig();
        motorLeftConfig.idleMode(IdleMode.kBrake);
        motorLeftConfig.inverted(!m_direction);
        motorLeftConfig.closedLoop.pidf(0.05, 0, 0, 0, null); // default
        motorLeftConfig.closedLoop.feedbackSensor(FeedbackSensor.kAlternateOrExternalEncoder);

        tryUntilOk(motorLeft, 5, ()->motorLeft.configure(motorLeftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));

        // config the right motor
        var motorRightConfig = new SparkMaxConfig();
        motorRightConfig.follow(motorLeft); // follows left
        motorRightConfig.inverted(m_direction);
        motorRightConfig.closedLoop.pidf(0.05, 0, 0, 0, null); // default

        tryUntilOk(motorRight, 5, ()->motorRight.configure(motorRightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));

        // motor controller
        motorController = motorLeft.getClosedLoopController();
    }
    @Override
    public void updateInputs(CoralIOInputs inputs) {
        inputs.speed = Math.abs(motorLeft.getEncoder().getVelocity());
    }

    @Override
    public void setDirection (boolean direction) {
        m_direction = direction;
        tryUntilOk(motorRight, 5, ()->motorRight.configure(new SparkMaxConfig().inverted(m_direction), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));
        tryUntilOk(motorLeft, 5, ()->motorLeft.configure(new SparkMaxConfig().inverted(!m_direction), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters));
    }

    @Override
    public void setSpeed (double speed) {
        motorLeft.set(speed);
    }

    @Override
    public void stopAll(){
        motorLeft.stopMotor();
        motorRight.stopMotor();
    }
}
