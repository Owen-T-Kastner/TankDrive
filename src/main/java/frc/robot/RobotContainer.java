
package frc.robot;

import frc.robot.commands.Backward;
import frc.robot.commands.Forward;
import frc.robot.commands.Rotate;
import frc.robot.commands.SpeedSet;
import frc.robot.subsystems.DriveBase;
import frc.robot.subsystems.DriveBaseIO;
import frc.robot.subsystems.DriveBaseIOSim;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;


public class RobotContainer {

  //joysticks
  Joystick joystickR;
  Joystick joystickL;

  //buttons
  JoystickButton button1;
  JoystickButton button2;

  // The robot's subsystems and commands are defined here...
 public DriveBase driver;
 public DriveBaseIO driveBaseIO;
  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
    driveBaseIO = new DriveBaseIOSim();
    driver = new DriveBase(driveBaseIO);
    joystickR = new Joystick(0);
    joystickL = new Joystick(1);
    button1 = new JoystickButton(joystickL, 1);
    button2 = new JoystickButton(joystickR, 1);
    button1.onTrue(new Rotate(driver, 90));
    button2.onTrue(new Rotate(driver, 45));
    SpeedSet speedsetter = new SpeedSet(driver, joystickL, joystickR);
    driver.setDefaultCommand(speedsetter);
  }

  private void configureBindings() {}


  @SuppressWarnings("unused")
  public Command getAutonomousCommand(double goalAngle) {
    SequentialCommandGroup autoOrder;
    Forward forward = new Forward(driver);
    Backward backward = new Backward(driver);
    Rotate rotate = new Rotate(driver, goalAngle);
    autoOrder = new SequentialCommandGroup(rotate);
    return autoOrder;
    
  }
}