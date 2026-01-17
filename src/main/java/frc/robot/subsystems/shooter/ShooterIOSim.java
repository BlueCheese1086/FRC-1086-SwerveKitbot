// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;

/** Add your docs here. */
public class ShooterIOSim implements ShooterIO {
    private final DCMotorSim sparkSim = new DCMotorSim(LinearSystemId.createDCMotorSystem(DCMotor.getNEO(1), 0.04, 1.0), DCMotor.getNEO(1));

    @Override
    public void setRollerSpeed(double speed) {
        sparkSim.update(0.020);
        Logger.recordOutput("Shooter/Voltage",speed);
        sparkSim.setInputVoltage(speed);
    }
}
