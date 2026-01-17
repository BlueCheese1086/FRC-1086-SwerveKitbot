// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import frc.robot.RobotMap;

/** Add your docs here. */
public class ShooterSparkMax implements ShooterIO {

    private SparkMax roller; 

    public ShooterSparkMax() {
        roller = new SparkMax(RobotMap.Tower.shooter, MotorType.kBrushless);

        SparkMaxConfig rollerConfig = new SparkMaxConfig(); 
        rollerConfig.inverted(true);
        rollerConfig.smartCurrentLimit(ShooterConstants.RollerMotorCurrentLimit); 
        roller.configure(rollerConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    @Override
    public void setRollerSpeed(double speed){
        roller.set(MathUtil.clamp(speed, -1.0, 1.0));
    }
}
