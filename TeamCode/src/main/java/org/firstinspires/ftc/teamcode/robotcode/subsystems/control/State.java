package org.firstinspires.ftc.teamcode.robotcode.subsystems.control;

public class State {
    private boolean state = false;

    public void set(boolean state) {
        this.state = state;
    }

    public boolean get() {
        return state;
    }
}
