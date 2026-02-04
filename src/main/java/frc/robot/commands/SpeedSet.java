
package frc.robot.commands;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveBase;

public class SpeedSet extends Command {
  DriveBase driveBase;
  double joyLY;
  double joyRY;
  Joystick joystickL;
  Joystick joystickR;

  /** Creates a new setSpeeds. */
  public SpeedSet(DriveBase driveBase, Joystick joystickL, Joystick joystickR) {
    this.driveBase = driveBase;
    this.joystickL = joystickL;
    this.joystickR = joystickR;
    addRequirements(driveBase);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    joyLY = joystickL.getY();
    joyRY = joystickR.getY();
    driveBase.setSpeed((Math.signum(joyLY) * Math.pow(joyLY, 2)) * 0.125, (Math.signum(joyRY) * Math.pow(joyRY, 2)) * 0.125);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    driveBase.setSpeed(0.0, 0.0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {

    return false;
  }
}
