package org.firstinspires.ftc.teamcode.robotcode.commandsystem;

import org.firstinspires.ftc.teamcode.robotcode.subsystems.control.WaitControl;

class Command {
    public Runnable command;
    public WaitControl controller;
    public Command(WaitControl controller, Runnable command) {
        this.command = command;
        this.controller = controller;
    }
}
