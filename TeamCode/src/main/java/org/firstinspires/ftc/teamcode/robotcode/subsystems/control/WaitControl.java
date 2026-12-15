package org.firstinspires.ftc.teamcode.robotcode.subsystems.control;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robotcode.subsystems.Subsystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WaitControl extends Subsystem {
    public boolean busy = false;
    public ElapsedTime timer = new ElapsedTime();
    private double waitTime;

    public boolean untilMode = false;

    private State time = new State();

    private List<State> waitStates = new ArrayList<>();
    public void wait(double seconds) {
        untilMode = false;
        timer.reset();
        waitTime = seconds;
        busy = true;
    }

    private boolean checkList(List<State> states) {
        for (State state : states) {
            if (!state.get()) {
                return false;
            }
        }
        return true;
    }
    public boolean getBusy() {
        if (untilMode) {
            if (checkList(waitStates)) {
                busy = false;
            }
            else {
                busy = true;
            }
        }
        else {
            if (timer.seconds() <= waitTime) {
                busy = true;
            }
            else {
                busy = false;
            }
        }
        return busy;
    }

    public void waitUntil(State... states) {
        untilMode = true;
        waitStates.addAll(Arrays.asList(states));
        busy = true;
    }


    @Override
    public void update() {
        if (untilMode) {
            if (checkList(waitStates)) {
                busy = false;
            }
            else {
                busy = true;
            }
        }
        else {
            if (timer.seconds() <= waitTime) {
                busy = true;
            }
            else {
                busy = false;
            }
        }
    }
}
