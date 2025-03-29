package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {

  @AutoLog
  public static class ElevatorIOInputs {
    public double position;
    public double velocity;
    public double volts;
  }

  public default void updateInputs(ElevatorIOInputs inputs) {}

  public default double getPosition() {
    return 0;
  }

  public default boolean getLimitState() {
    return true;
  }

  public default void setTargetVelocity() {}

  public default void setTargetPosition(double setpoint) {}

  public default void setVoltage(double voltage) {}

  public default void stop() {}

  public default void goUp() {}

  public default void goDown() {}

  public default void resetEncoder() {}
}
