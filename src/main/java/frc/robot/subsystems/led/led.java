package frc.robot.subsystems.led;

import static edu.wpi.first.units.Units.Percent;
import static edu.wpi.first.units.Units.Second;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.AddressableLEDBufferView;
import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj.LEDPattern.GradientType;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.function.DoubleSupplier;

public class led extends SubsystemBase {

  AddressableLED m_led = new AddressableLED(3);

  AddressableLEDBuffer m_ledBuffer = new AddressableLEDBuffer(55);
  AddressableLEDBufferView m_left = m_ledBuffer.createView(0, 26);
  AddressableLEDBufferView m_right = m_ledBuffer.createView(27, 54);

  private Color currentColor = Color.kWhite;

  public led() {

    m_led.setLength(m_ledBuffer.getLength());

    m_led.setData(m_ledBuffer);
    m_led.start();

    runPattern(
        LEDPattern.gradient(GradientType.kDiscontinuous, Color.kPurple, Color.kDarkCyan)
            .scrollAtRelativeSpeed(Percent.per(Second).of(10)));
  }

  public Command runPattern(LEDPattern pattern) {
    return run(
        () -> {
          pattern.applyTo(m_ledBuffer);
        });
  }

  @Override
  public void periodic() {
    m_led.setData(m_ledBuffer);
  }

  public void setColor(Color color) {
    currentColor = color;
  }

  public Color getColor() {
    return currentColor;
  }

  public Command runElevatorPattern(DoubleSupplier progressSupplier, Color color) {
    LEDPattern basePattern = LEDPattern.solid(color);
    LEDPattern pattern = basePattern.mask(LEDPattern.progressMaskLayer(progressSupplier));
    return run(
        () -> {
          pattern.applyTo(m_left);
          pattern.applyTo(m_right);
        });
  }

  public Command runDefaultPattern() {
    return run(
        () -> {
          LEDPattern pattern =
              LEDPattern.gradient(GradientType.kDiscontinuous, Color.kPurple, Color.kDarkCyan)
                  .scrollAtRelativeSpeed(Percent.per(Second).of(25));

          pattern.applyTo(m_ledBuffer);
        });
  }
}
