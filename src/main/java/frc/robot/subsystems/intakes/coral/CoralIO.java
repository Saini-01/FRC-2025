package frc.robot.subsystems.intakes.coral;


import org.littletonrobotics.junction.AutoLog;

public interface CoralIO {
    @AutoLog

    public static class CoralIOInputs {
        public double speed = 0.0;
    }

    public default void updateInputs(CoralIOInputs inputs) {}
    public default void setDirection(boolean direction) {} // out is true, in is false
    public default void setSpeed(double speed) {}
    public default void stopAll() {}
}
