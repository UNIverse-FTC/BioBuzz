package org.firstinspires.ftc.teamcode.meet1.subsystems.control;

import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Launcher;

public class LauncherControl extends Launcher implements Control {
    public LauncherControl(RobotHardware robotHardware) {
        super(robotHardware);
    }

    @Override
    public boolean isBusy() {
        return false;
    }
}
