package org.firstinspires.ftc.teamcode.meet1.subsystems.control;

import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.meet1.util.Blackboard;
import org.firstinspires.ftc.teamcode.meet1.util.Debug;

public class LauncherControl extends Launcher implements Controller {
    public LauncherControl(RobotHardware robotHardware) {
        super(robotHardware);
    }

    public void activate() {
        shoot(Blackboard.globalDistance);
    }
    public State ready = new State();
    @Override
    protected void childUpdate() {
        if (ready1 && ready2) {

            this.ready.set(true);
        }
        else {
            this.ready.set(false);
        }
        Debug.telemetry.addLine(ready1 + " " + ready2);
    }
}
