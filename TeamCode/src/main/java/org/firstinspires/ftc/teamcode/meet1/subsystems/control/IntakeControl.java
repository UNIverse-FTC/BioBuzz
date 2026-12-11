package org.firstinspires.ftc.teamcode.meet1.subsystems.control;

import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Intake;

public class IntakeControl extends Intake implements Control {

    private boolean busy = false;
    public IntakeControl(RobotHardware robotHardware) {
        super(robotHardware);
    }

    @Override
    public boolean isBusy() {
        return busy;
    }

    public void activate() {
        busy = true;
        suck();
    }

    public void deactivate() {
        busy = false;
        stoppySloppy();
    }
}
