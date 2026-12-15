package org.firstinspires.ftc.teamcode.robotcode.commandsystem;

import org.firstinspires.ftc.teamcode.robotcode.subsystems.RobotSystem;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.control.State;

import java.util.ArrayList;
import java.util.List;


public class CommandScript {

    private final List<Command> commands;

    private CommandScript(Builder builder) {
        commands = new ArrayList<>();
        commands.addAll(builder.commands);
    }


    public List<Command> get() {
        return commands;
    }


    public static class Builder {

        private final List<Command> commands;
        private RobotSystem robotSystem;
        public Builder(RobotSystem robotSystem) {
            this.commands = new ArrayList<>();
            this.robotSystem = robotSystem;
        }


        public Builder addCommand(Runnable command) {
            this.commands.add(new Command(null, command));
            return this;
        }

        public Builder addPause(double seconds) {
           this.commands.add(new Command(robotSystem.utilControl, () -> robotSystem.utilControl.wait(seconds)));
           return this;
        }

        public Builder addPauseUntil(State... state) {
            commands.add(new Command(robotSystem.utilControl, () -> robotSystem.utilControl.waitUntil(state)));
            return this;
        }


        public CommandScript build() {
            return new CommandScript(this);
        }
    }
}
