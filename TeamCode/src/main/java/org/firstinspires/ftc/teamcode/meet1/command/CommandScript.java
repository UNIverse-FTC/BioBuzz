package org.firstinspires.ftc.teamcode.meet1.command;

import org.firstinspires.ftc.teamcode.meet1.subsystems.RobotSystem;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.Controller;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.State;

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

        public Builder addIntakeCommand(Runnable command) {
            Controller controller = robotSystem.intakeControl;
            this.commands.add(new Command(controller, command));
            return this;
        }

        public Builder addCommand(Runnable command) {
            Controller controller = null;
            this.commands.add(new Command(controller, command));
            return this;
        }

        public Builder addPause(int seconds) {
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
