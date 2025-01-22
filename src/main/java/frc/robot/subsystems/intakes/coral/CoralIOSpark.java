package frc.robot.subsystems.intakes.coral;

import com.revrobotics.CANSparkMax;
import com.revrobotics.CANSparkMaxLowLevel.MotorType;

public class CoralIOSpark implements CoralIO {
    private final CANSparkMax intakeFront = new CANSparkMax(0, MotorType.kBrushless);
    private final CANSparkMax intakeBack = new CANSparkMax(1, MotorType.kBrushless);

    @Override
    public
}
