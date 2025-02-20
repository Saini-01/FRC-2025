package frc.robot.subsystems.intakes.algae;

import org.littletonrobotics.junction.AutoLog;

public interface AlgaeIO {

  @AutoLog
  public static class AlgaeIOInputs {
    public double position;
  }

  public default void updateInputs(AlgaeIOInputs inputs) {}

  public default void stop() {}

  public default void setPivot(double setpoint) {}

  public default void runIntake(double speed) {}

  public default void stopIntake() {}

  public default void stopPivot() {}

  public default void setPivotSpeed(double speed) {}
}
