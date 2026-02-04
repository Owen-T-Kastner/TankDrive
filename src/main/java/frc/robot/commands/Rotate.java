package frc.robot.commands;

import edu.wpi.first.math.controller.PIDController;
//import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveBase;

public class Rotate extends Command {

    DriveBase driveBaseAuto;
    double goal;
    double angle;
    double initial;
    double goalConvert;
    double error;
    double KP;
    double KD;
    double KI;
    double lastError = 0;
    double difference;
    double totalError = 0;
    double output;
    PIDController pid;

    public Rotate(DriveBase driver, double goalAngle) {
        this.goal = goalAngle;
        this.driveBaseAuto = driver;
        addRequirements(driveBaseAuto);
    }

    public void initialize() {
        initial = driveBaseAuto.navX.getAngle();
        KI = 0.00025; //Ki
        KD = 0.0002; //Kd
        KP = 0.00275; // Kp
        pid = new PIDController(KP, KI, KD);
    }

    public void execute() {
        angle = initial - driveBaseAuto.navX.getAngle();
        lastError = error;
        error = angle - goal;
        difference = (error - lastError);
        totalError = totalError + error;


        output = pid.calculate(angle, goal);
        driveBaseAuto.setSpeed(-output, output);
        //SmartDashboard.putNumber("Speed", error * KP);
        //SmartDashboard.putNumber("error", error);
        //SmartDashboard.putNumber("robot_angle", angle);
        System.out.println("output: " + output);
    }

    public void end() {
        driveBaseAuto.setSpeed(0.0, 0.0);
        System.out.println("Command finished.");
    }

    public boolean isFinished() {

        // margin of error of +-1 degree
          if (Math.signum(goalConvert) == -1) {
            if (error <= 0.5 && error >= -0.5) {
                return true;
            } else {
                return false;
            }
        } else {
            if (error >= -0.5 && error <= 0.5) {
                return true;
            } else {
                return false;
            }
        }
    } 
}