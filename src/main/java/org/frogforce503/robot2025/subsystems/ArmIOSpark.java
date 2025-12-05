package org.frogforce503.robot2025.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

public class ArmIOSpark implements ArmIO{
    SparkMax encoder;

    SparkMaxConfig config;

    public ArmIOSpark(){

    }

    public void updateInputs(ArmIOData inputs);

    public double getPosition(){}

    public double getVelocity(){}

    public void setPosition(){}

    public void setPID(){}

    public void setOperatingMode(){}

    public void stop(){}

    public void reset(){}
}
