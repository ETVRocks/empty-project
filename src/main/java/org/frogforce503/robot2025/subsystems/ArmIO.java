package org.frogforce503.robot2025.subsystems;

import org.littletonrobotics.junction.AutoLog;

public interface ArmIO {

    @AutoLog
    class ArmIOInputs{
        ArmIOData data = new ArmIOData(0, 0, false, 0, 0, 0);
    }

    record ArmIOData(
        double positionRadians, 
        double velocityRadians, 
        boolean isMotorConnected, 
        double motorTemperature, 
        double motorVoltage, 
        double motorCurrent){}

    public void updateInputs(ArmIOData inputs);

    public double getPosition();

    public double getVelocity();

    public void setPosition();

    public void setPID();

    public void setOperatingMode();

    public void stop();

    public void reset();
}
