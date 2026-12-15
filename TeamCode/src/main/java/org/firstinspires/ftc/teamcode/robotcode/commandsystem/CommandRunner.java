package org.firstinspires.ftc.teamcode.robotcode.commandsystem;

import com.qualcomm.robotcore.util.RobotLog;

import org.firstinspires.ftc.teamcode.robotcode.subsystems.control.WaitControl;

import java.util.ArrayList;
import java.util.List;

public class CommandRunner {
    private RunnerState state;
    private List<Command> commands;
    private final List<Command> completedCommands = new ArrayList<>();

    private int commandIndex = 0;

    private void reset() {
        commands.clear();
        completedCommands.clear();
        commandIndex = 0;
    }

    public void update() {
        switch (state) {
            case IDLE:
                break;
            case RUNNING:
                Command currentCommand = commands.get(commandIndex);
                if (completedCommands.contains(currentCommand)) {
                    currentCommand.command.run();
                    completedCommands.add(currentCommand);
                }
                if (currentCommand.controller != null) {
                    WaitControl waitControl = ((WaitControl) currentCommand.controller);
                    if (waitControl.getBusy()) {
                        RobotLog.aa("Command", "wait BUSY");
                        break;
                    }
                }
                if (commandIndex + 1 < completedCommands.size()) {
                    commandIndex++;
                }
                else {
                    state = RunnerState.IDLE;
                }
                break;
        }
    }

    public void runCommand(CommandScript command) {
        reset();
        this.commands = command.get();
        state = RunnerState.RUNNING;

    }
}
