package frc.robot.subsystems.led;

import static edu.wpi.first.units.Units.Seconds;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj.LEDPattern.GradientType;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class led extends SubsystemBase {

  AddressableLED m_led = new AddressableLED(7);
  AddressableLEDBuffer m_ledBuffer = new AddressableLEDBuffer(350);

  public led() {
    m_led.setLength(m_ledBuffer.getLength());

    m_led.start();

    setDefaultCommand(
        runPattern(
            LEDPattern.gradient(GradientType.kContinuous, Color.kGreen, Color.kGold)
                .breathe(Seconds.of(2))));
  }

  public Command runPattern(LEDPattern pattern) {
    return run(() -> pattern.applyTo(m_ledBuffer));
  }

  @Override
  public void periodic() {
    m_led.setData(m_ledBuffer);
  }
}
