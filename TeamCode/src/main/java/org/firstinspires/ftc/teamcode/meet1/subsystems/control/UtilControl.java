package org.firstinspires.ftc.teamcode.meet1.subsystems.control;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.meet1.subsystems.Subsystem;

public class UtilControl extends Subsystem implements Control {
    private boolean busy = false;
    private ElapsedTime timer = new ElapsedTime();
    private boolean timing = false;
    private int waitTime;
    public void wait(int seconds) {
        timer.reset();
        timing = true;
        waitTime = seconds;
    }


    @Override
    public boolean isBusy() {
        return !timing;
    }

    @Override
    public void update() {
        if (timing && timer.seconds() >= waitTime) {
            timing = false;
        }
    }
}
