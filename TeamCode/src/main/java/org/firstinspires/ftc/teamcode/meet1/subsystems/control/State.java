package org.firstinspires.ftc.teamcode.meet1.subsystems.control;

public class State {
    private boolean state = false;

    public void set(boolean state) {
        this.state = state;
    }

    public boolean get() {
        return state;
    }
}
