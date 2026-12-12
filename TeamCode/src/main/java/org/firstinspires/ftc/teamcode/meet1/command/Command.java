package org.firstinspires.ftc.teamcode.meet1.command;

import org.firstinspires.ftc.teamcode.meet1.subsystems.control.Controller;

class Command {
    public Runnable command;
    public Controller controller;

    public boolean completed = false;
    public Command(Controller controller, Runnable command) {
        this.command = command;
        this.controller = controller;
    }
}
