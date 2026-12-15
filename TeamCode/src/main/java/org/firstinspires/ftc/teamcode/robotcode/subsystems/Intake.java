package org.firstinspires.ftc.teamcode.robotcode.subsystems;

import org.firstinspires.ftc.teamcode.robotcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.robotcode.util.Debug;


import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
public class Intake extends Subsystem {

    MotorEx intakeMotor;
    private double targetRPM = 0;

    private double RPM = 0;

    protected boolean ready = false;
    public Intake(RobotHardware robotHardware) {
        intakeMotor = robotHardware.intake;
    }


    public void activate() {
        targetRPM = 400;
    }
    public void eject() {
        targetRPM = -100;
    }

    public void stop() {
        targetRPM = 0;
    }

    @Override
    public void update() {

        intakeMotor.set(targetRPM / (435 * 0.9));
        RPM = intakeMotor.getCorrectedVelocity() / intakeMotor.getCPR() * 60;

        Debug.panelsTelemetry.addData("Intake Target", targetRPM);
        Debug.panelsTelemetry.addData("Intake RPM", RPM);

        ready = Math.abs(RPM - targetRPM) < 100;
    }





}
