package org.firstinspires.ftc.teamcode.meet1.subsystems;

import org.firstinspires.ftc.teamcode.meet1.command.Controller;
import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.IntakeControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.LauncherControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.UtilControl;

public class RobotSystems {
    public LauncherControl launcherControl;
    public IntakeControl intakeControl;
    public UtilControl utilControl;

    public Controller controller;

    public RobotSystems(RobotHardware robotHardware) {
        launcherControl = new LauncherControl(robotHardware);
        intakeControl = new IntakeControl(robotHardware);
        utilControl = new UtilControl();

        controller = new Controller(this);
    }

    public void update() {
        launcherControl.update();
        intakeControl.update();
        utilControl.update();
    }

}
