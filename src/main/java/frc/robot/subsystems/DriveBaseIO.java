package frc.robot.subsystems;

import org.littletonrobotics.junction.AutoLog;

public interface DriveBaseIO {
   @AutoLog
   public class DriveBaseIOInputs {
      public double velocityL = 0.0;
      public double velocityR = 0.0;
      public double positionL = 0.0;
      public double positionR = 0.0;
      public double VoltageL = 0.0;
      public double VoltageR = 0.0;
      public double CurrentL = 0.0;
      public double CurrentR = 0.0;
   }

   public void setSpeed(double dutyCycleLeft, double dutyCycleRight);

   public double getRotationL();

   public double getRotationR();

   public void updateInputs(DriveBaseIOInputs inputs);

}
