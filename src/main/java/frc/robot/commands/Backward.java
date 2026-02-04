package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveBase;

public class Backward extends Command {
    DriveBase driveBaseAuto;
    double radius;
    double gearRatio;
    double circumference;
    double goal;
    double position;
    double initial;

    public Backward(DriveBase driver){
        this.driveBaseAuto = driver;
        addRequirements(driveBaseAuto);
    }

    public void initialize(){
        radius = 3;
        gearRatio = 10.71;
        circumference = radius * 2 * Math.PI;
        goal = 37.7;
        initial = driveBaseAuto.getRotationL();
        driveBaseAuto.setSpeed(-0.1, -0.1);
    }

    public void execute(){
        //nothing should be in here
    }

    public void end(){
        driveBaseAuto.setSpeed(0.0, 0.0);
    }

    public boolean isFinished(){

        position = driveBaseAuto.getRotationL();

        if (position * 1/10.71 * circumference * -1 >= goal + initial * 1/10.71 * circumference * -1){
            return true;
        }
        else {
            return false;
        }
    }
}
