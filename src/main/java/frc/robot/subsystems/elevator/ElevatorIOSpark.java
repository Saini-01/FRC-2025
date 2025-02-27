package frc.robot.subsystems.elevator;

import static frc.robot.util.SparkUtil.*;

import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;

public class ElevatorIOSpark implements ElevatorIO {
  private final SparkBase elevatorMotorLeft;
  private final SparkBase elevatorMotorRight;
  private final SparkClosedLoopController elevatorMotorLeftController;
  private TrapezoidProfile profile;
  private TrapezoidProfile.State targetState;
  private TrapezoidProfile.State state;
  private TrapezoidProfile.State goal;
  private double setpoint;
  private double feedforward;
  private Timer timer;
  // private final DigitalInput limitSwitchBottom;
  // private final DigitalInput limitSwitchTop;

  public ElevatorIOSpark() {
    // Replace with encoder value of elevator's "zero" position
    setpoint = 0.0;

    // Create both SparkMax motor controllers
    elevatorMotorLeft = new SparkMax(Constants.Elevator.elevatorLeft, MotorType.kBrushless);
    elevatorMotorRight = new SparkMax(Constants.Elevator.elevatorRight, MotorType.kBrushless);

    // Config for left elevator motor controller
    var elevatorMotorLeftConfig = new SparkMaxConfig();
    elevatorMotorLeftConfig.idleMode(IdleMode.kBrake);
    elevatorMotorLeftConfig.closedLoop.pid(0.017, 0.00002, 0.007);
    elevatorMotorLeftConfig.closedLoop.iZone(6);
    elevatorMotorLeftConfig.closedLoopRampRate(2.0);
    elevatorMotorLeftConfig.smartCurrentLimit(40);
    // elevatorMotorLeftConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder);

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
    elevatorMotorLeftConfig.smartCurrentLimit(40);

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

    timer = new Timer();
    timer.start();
    timer.reset();

    updateMotionProfile();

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

  public void setTargetPosition(double mSetpoint) {
    if (mSetpoint != setpoint) {
      setpoint = mSetpoint;
      updateMotionProfile();
    }
    updateMotionProfile();
    goTo();
  }

  private void updateMotionProfile() {
    state =
        new TrapezoidProfile.State(
            elevatorMotorLeft.getEncoder().getPosition(),
            elevatorMotorLeft.getEncoder().getVelocity());
    goal = new TrapezoidProfile.State(setpoint, 0.0);
    profile =
        new TrapezoidProfile(
            new TrapezoidProfile.Constraints(
                Constants.Elevator.elevatorMaxVelocity,
                Constants.Elevator.elevatorMaxAcceleration));
    timer.reset();
  }

  private void goTo() {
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
    // elevatorMotorLeftController.setReference(setpoint, ControlType.kPosition);
    // }
    double elapsedTime = timer.get();
    if (profile.isFinished(elapsedTime)) {
      targetState = new TrapezoidProfile.State(setpoint, 0.0);
    } else {
      targetState = profile.calculate(elapsedTime, state, goal);
    }
    feedforward =
        new ElevatorFeedforward(Constants.Elevator.ks, Constants.Elevator.kg, Constants.Elevator.kv)
            .calculate(targetState.velocity);
    elevatorMotorLeftController.setReference(
        targetState.position, ControlType.kPosition, ClosedLoopSlot.kSlot0, feedforward);
  }

  public void applyVoltage(double volts) {
    elevatorMotorLeft.setVoltage(volts);
  }

  public void stop() {
    elevatorMotorLeft.stopMotor();
    elevatorMotorRight.stopMotor();
  }

  public double getPosition() {
    return elevatorMotorLeft.getEncoder().getPosition();
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    inputs.position = elevatorMotorLeft.getEncoder().getPosition();
    inputs.volts = elevatorMotorLeft.getBusVoltage() * elevatorMotorLeft.getAppliedOutput();
    inputs.velocity = elevatorMotorLeft.getEncoder().getVelocity();
  }

  @Override
  public void resetEncoder() {
    elevatorMotorLeft.getEncoder().setPosition(0);
    elevatorMotorRight.getEncoder().setPosition(0);
  }
}
