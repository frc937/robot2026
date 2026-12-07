// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystem;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.LEDConstants;

public class AddressableLEDs extends SubsystemBase {

  private AddressableLED addressableLED;
  private AddressableLEDBuffer buffer;
  /** Creates a new AddressableLEDs. */
  public AddressableLEDs() {
    this.addressableLED = new AddressableLED(LEDConstants.LEDPort);
    this.buffer = new AddressableLEDBuffer(LEDConstants.LEDLength);

    addressableLED.setLength(buffer.getLength());
    addressableLED.start();

    setDefaultCommand(runPattern(LEDPattern.solid(Color.kWhite)));
  }

  @Override
  public void periodic() {
    addressableLED.setData(buffer);
  }

  public Command runPattern(LEDPattern pattern) {
    return run(() -> pattern.applyTo(buffer));
  }
}
