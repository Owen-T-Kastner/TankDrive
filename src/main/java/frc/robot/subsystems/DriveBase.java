
package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;
import com.studica.frc.AHRS;
import com.studica.frc.AHRS.NavXComType;

public class DriveBase extends SubsystemBase {

  DriveBaseIO driveBaseIO;
  DriveBaseIOInputsAutoLogged inputs = new DriveBaseIOInputsAutoLogged();
  public final AHRS navX = new AHRS(NavXComType.kMXP_SPI, (100));

  public DriveBase(DriveBaseIO driveBaseIO) {
    this.driveBaseIO = driveBaseIO;
  }

  @Override
  public void periodic() {
    driveBaseIO.updateInputs(inputs);
    Logger.processInputs("DriveBase", inputs);
  }

  public void setSpeed(double dutyCycleLeft, double dutyCycleRight) {
    driveBaseIO.setSpeed(dutyCycleLeft, dutyCycleRight);
  }

  public double getRotationR() {
    return driveBaseIO.getRotationR();
  }

  public double getRotationL() {
    return driveBaseIO.getRotationL();
  }
}