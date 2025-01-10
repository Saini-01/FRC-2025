package frc.robot.subsystems.led;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;


public class led extends SubsystemBase{
    
    AddressableLED m_led = new AddressableLED(0);
    AddressableLEDBuffer m_ledBuffer = new AddressableLEDBuffer(350);
    int m_rainbowFirstPixelHue = 0;
    String colorVal;

    public led() {
        m_led.setLength(m_ledBuffer.getLength());
        for (var i = 0; i < m_ledBuffer.getLength(); i++) {
          m_rainbowFirstPixelHue %= 180;
          // Calculate the hue - hue is easier for rainbows because the color
          // shape is a circle so only one value needs to precess
          final var hue = (m_rainbowFirstPixelHue + (i * 180 / m_ledBuffer.getLength())) % 180;
          // Set the value
          m_ledBuffer.setHSV(i, hue, 255, 255);
          // Increase by to make the rainbow "move"
          // Check bounds
        }
        m_led.setData(m_ledBuffer);
        m_led.start();
    }
    
      public void periodic() {
        Logger.recordOutput("Led/ColorValue", colorVal);
      }
    
  
}
