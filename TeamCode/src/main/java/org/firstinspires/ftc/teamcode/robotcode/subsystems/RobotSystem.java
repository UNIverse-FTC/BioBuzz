package org.firstinspires.ftc.teamcode.robotcode.subsystems;

import org.firstinspires.ftc.teamcode.robotcode.commandsystem.CommandRunner;
import org.firstinspires.ftc.teamcode.robotcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.control.WaitControl;

public class RobotSystem {
    public Launcher launcher;
    public Intake intake;
    public WaitControl utilControl;
    public Drivetrain drivetrain;

    public CommandRunner controller;

    public RobotSystem(RobotHardware robotHardware) {
        launcher = new Launcher(robotHardware);
        intake = new Intake(robotHardware);
        drivetrain = new Drivetrain(robotHardware);
        utilControl = new WaitControl();

        controller = new CommandRunner();
    }

    public void update() {
        controller.update();
        launcher.update();
        intake.update();
        utilControl.update();
        drivetrain.update();
    }

}
