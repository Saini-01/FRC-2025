package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {

  @AutoLog
  public static class ElevatorIOInputs {
    public double position;
  }

  public default void updateInputs(ElevatorIOInputs inputs) {}

  public default void goTo(double setpoint) {}

  public default void stop() {}

  public default void goUp() {}

  public default void goDown() {}

  public default void resetEncoder() {}
}
