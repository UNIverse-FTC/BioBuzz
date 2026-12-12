package org.firstinspires.ftc.teamcode.meet1.subsystems.control;

import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Intake;

public class IntakeControl extends Intake implements Controller {

    private boolean busy = false;
    public State ready = new State();
    public IntakeControl(RobotHardware robotHardware) {
        super(robotHardware);

    }

    @Override
    protected void childUpdate() {
        if (super.ready) {
            this.ready.set(true);
        }
        else {
            this.ready.set(false);
        }
    }

    public void activate() {
        suck();
    }

    public void deactivate() {
        stoppySloppy();
    }
}
