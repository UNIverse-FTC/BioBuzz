package org.firstinspires.ftc.teamcode.meet1.subsystems;

import org.firstinspires.ftc.teamcode.meet1.command.CommandRunner;
import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.DrivetrainControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.IntakeControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.LauncherControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.WaitControl;

public class RobotSystem {
    public LauncherControl launcherControl;
    public IntakeControl intakeControl;
    public WaitControl utilControl;
    public DrivetrainControl drivetrainControl;

    public CommandRunner controller;

    public RobotSystem(RobotHardware robotHardware) {
        launcherControl = new LauncherControl(robotHardware);
        intakeControl = new IntakeControl(robotHardware);
        drivetrainControl = new DrivetrainControl(robotHardware);
        utilControl = new WaitControl();

        controller = new CommandRunner(this);
    }

    public void update() {
        launcherControl.update();
        intakeControl.update();
        utilControl.update();
        drivetrainControl.update();
    }

}
