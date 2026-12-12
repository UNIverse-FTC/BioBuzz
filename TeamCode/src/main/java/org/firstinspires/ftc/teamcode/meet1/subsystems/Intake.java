package org.firstinspires.ftc.teamcode.meet1.subsystems;

import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.util.CustomPID;
import org.firstinspires.ftc.teamcode.meet1.util.Debug;


import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
public class Intake extends Subsystem {

    MotorEx intakeMotor;
    private double targetRPM = 0;

    private double RPM = 0;

    protected boolean ready = false;
    public Intake(RobotHardware robotHardware) {
        intakeMotor = robotHardware.intake;
    }


    public void suck() {
        targetRPM = 400;
    }
    public void eject() {
        targetRPM = -400;
    }

    public void stoppySloppy() {
        targetRPM = 0;
    }

    @Override
    public void update() {

        intakeMotor.set(targetRPM / (435 * 0.9));
        RPM = intakeMotor.getCorrectedVelocity() / intakeMotor.getCPR() * 60;

        Debug.panelsTelemetry.addData("Intake Target", targetRPM);
        Debug.panelsTelemetry.addData("Intake RPM", RPM);

        ready = Math.abs(RPM - targetRPM) < 100;
        childUpdate();
    }

    protected void childUpdate() {}




}
