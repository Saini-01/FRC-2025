package frc.robot.subsystems.intakes.coral;

import org.littletonrobotics.junction.AutoLog;

public interface CoralIO {
  @AutoLog
  public static class CoralIOInputs {
    public double speed = 0.0;
    // public double intakeSpeed = 0.0;
  }

  public default void updateInputs(CoralIOInputs inputs) {}

  public default void setSpeed(double speed) {}

  // public default void runIntake(double intakeSpeed) {}

  public default void stopAll() {}

  // public default void stopIntake() {}
}
