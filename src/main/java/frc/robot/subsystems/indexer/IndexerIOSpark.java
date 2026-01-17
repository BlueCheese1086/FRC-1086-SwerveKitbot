// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.indexer;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import frc.robot.RobotMap;

/** Add your docs here. */
public class IndexerIOSpark implements IndexerIO {
    private final SparkMax spark;
    public IndexerIOSpark() {
        spark = new SparkMax(RobotMap.Tower.indexer, MotorType.kBrushed);
        SparkMaxConfig config = new SparkMaxConfig();
    }

    @Override
    public void setVolts(double volts) {
        spark.set(volts/12.0);
    }
}
