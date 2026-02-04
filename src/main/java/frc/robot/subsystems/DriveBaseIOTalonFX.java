package frc.robot.subsystems;

import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

public class DriveBaseIOTalonFX implements DriveBaseIO {

    TalonFX rightMotor;
    TalonFX leftMotor;
    TalonFX rightFollow;
    TalonFX leftFollow;

    public DriveBaseIOTalonFX() {
        rightMotor = new TalonFX(1);
        rightFollow = new TalonFX(2);
        rightFollow.setControl(new Follower(1, MotorAlignmentValue.Aligned));
        leftMotor = new TalonFX(3);
        MotorOutputConfigs moc = new MotorOutputConfigs();
        moc.Inverted = InvertedValue.Clockwise_Positive;
        leftMotor.getConfigurator().apply(moc);
        leftFollow = new TalonFX(4);
        leftFollow.setControl(new Follower(3, MotorAlignmentValue.Aligned));
    }

    @Override
    public void setSpeed(double dutyCycleLeft, double dutyCycleRight) {
        leftMotor.set(dutyCycleLeft);  
        rightMotor.set(dutyCycleRight);
    }

    @Override
    public void updateInputs(DriveBaseIOInputs inputs) {
    inputs.velocityL = leftMotor.getVelocity().getValueAsDouble();
    inputs.velocityR = rightMotor.getVelocity().getValueAsDouble();
    inputs.positionL = leftMotor.getPosition().getValueAsDouble();
    inputs.positionR = rightMotor.getPosition().getValueAsDouble();
    inputs.VoltageL = leftMotor.getMotorVoltage().getValueAsDouble();
    inputs.VoltageR = rightMotor.getMotorVoltage().getValueAsDouble();
    inputs.CurrentL = leftMotor.getSupplyCurrent().getValueAsDouble();
    inputs.CurrentR = rightMotor.getSupplyCurrent().getValueAsDouble();
    }

    @Override
    public double getRotationL() {
        return leftMotor.getPosition().getValueAsDouble();
    }

    @Override
    public double getRotationR() {
        return rightMotor.getPosition().getValueAsDouble();
    }
}