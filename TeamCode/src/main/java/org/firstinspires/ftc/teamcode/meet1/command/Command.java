package org.firstinspires.ftc.teamcode.meet1.command;

import org.firstinspires.ftc.teamcode.meet1.subsystems.control.Control;

import java.util.Arrays;
import java.util.List;

public class Command {
    public Runnable command;
    public Control controller;

    public boolean completed = false;
    public Command(Control controller, Runnable command) {
        this.command = command;
        this.controller = controller;
    }
}
