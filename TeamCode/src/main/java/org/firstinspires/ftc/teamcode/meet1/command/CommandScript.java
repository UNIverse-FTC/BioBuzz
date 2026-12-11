package org.firstinspires.ftc.teamcode.meet1.command;

import org.firstinspires.ftc.teamcode.meet1.subsystems.control.Control;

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

        private final List<Command> commands;public Builder() {
            this.commands = new ArrayList<>();
        }

        public Builder addCommand(Control controller, Runnable command) {
            this.commands.add(new Command(controller, command));
            return this;
        }

        public Builder addPause(int seconds) {
            this.commands.add(StaticCommands.wait(seconds));
            return this;
        }

        public CommandScript build() {
            return new CommandScript(this);
        }
    }
}
