// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.motor_util.MotorSRX;
import frc.robot.motor_util.PID;

public class TestSubsystem extends SubsystemBase {
    private final int ID = 1;

    private final double kP = 1;
    private final double kI = 0;
    private final double kD = 0; 

    private MotorSRX motor; 
    private PID pid = new PID("Test PID", kP, kI, kD, false);
    private boolean isBrakeMode = false;

    public TestSubsystem(CommandXboxController controller) {
        motor = new MotorSRX("Test Motor", ID, 0, controller, false);
        motor.PIDToMotor(pid, 0, 0);
        motor.setBrakeMode(isBrakeMode);
    }

    @Override
    public void periodic() {

    }
}
