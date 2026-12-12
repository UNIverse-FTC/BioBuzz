package org.firstinspires.ftc.teamcode.meet1.subsystems.control;

import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Drivetrain;

public class DrivetrainControl extends Drivetrain implements Controller {

    public State velocityLow = new State();
    public State aimed = new State();
    public DrivetrainControl(RobotHardware hardware) {
        super(hardware);
        velocityLow.set(false);
    }

    public void activateAim() {
        aim(true);
    }

    public void deactivateAim() {
        aim(false);
    }

    @Override
    protected void childUpdate() {
        if (Math.hypot(follower.velocity().vx, follower.velocity().vy) < 1) {
            velocityLow.set(true);
        }
        else {
            velocityLow.set(false);
        }
        double error = Math.abs(robotPosition.heading() - targetHeading);
        if (error < Math.toRadians(10)) {
            aimed.set(true);
        }
        else {
            aimed.set(false);
        }

    }
}
