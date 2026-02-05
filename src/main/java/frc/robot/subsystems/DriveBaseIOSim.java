package frc.robot.subsystems;

import edu.wpi.first.math.Matrix;
import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.numbers.N2;
import edu.wpi.first.math.numbers.N7;
import edu.wpi.first.math.system.LinearSystem;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.simulation.DifferentialDrivetrainSim;

public class DriveBaseIOSim implements DriveBaseIO {

    private final DCMotor driveGear = new DCMotor(12, 4.69, 257, 1.5, 6380, 2);
    private final DifferentialDrivetrainSim tanksim;
    double SpeedL;
    double SpeedR;

    public DriveBaseIOSim() {
        LinearSystem<N2, N2, N2> plant = LinearSystemId.createDrivetrainVelocitySystem(DCMotor.getFalcon500(2), 20,
                Units.inchesToMeters(3), Units.inchesToMeters(7.5625), 1.72, 3.87);
        Matrix<N7, N1> stdevs = VecBuilder.fill(0.001, 0.001, 0.001, 0.1, 0.1, 0.005, 0.005);
        tanksim = new DifferentialDrivetrainSim(plant, driveGear, 3.87, Units.inchesToMeters(3),
                Units.inchesToMeters(15.125), stdevs);
    };

    @Override
    public void setSpeed(double dutyCycleLeft, double dutyCycleRight) {
        SpeedL = dutyCycleLeft * 12;
        SpeedR = dutyCycleRight * 12;
        tanksim.setInputs(dutyCycleLeft, dutyCycleRight);
    }

    @Override
    public double getRotationL() {
        return tanksim.getLeftPositionMeters();
    }

    @Override
    public double getRotationR() {
        return tanksim.getRightPositionMeters();
    }

    @Override
    public void updateInputs(DriveBaseIOInputs inputs) {
        tanksim.update(0.02);
        inputs.velocityL = Units.metersToInches(tanksim.getLeftVelocityMetersPerSecond());
        inputs.velocityR = Units.metersToInches(tanksim.getRightVelocityMetersPerSecond());
        inputs.positionL = Units.metersToInches(tanksim.getLeftPositionMeters());
        inputs.positionR = Units.metersToInches(tanksim.getRightPositionMeters());
        inputs.CurrentL = tanksim.getLeftCurrentDrawAmps();
        inputs.CurrentR = tanksim.getRightCurrentDrawAmps();
        inputs.VoltageL = SpeedL;
        inputs.VoltageR = SpeedR;
    }
}