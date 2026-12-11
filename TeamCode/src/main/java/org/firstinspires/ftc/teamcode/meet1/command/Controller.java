package org.firstinspires.ftc.teamcode.meet1.command;

import org.firstinspires.ftc.teamcode.meet1.subsystems.RobotSystems;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.IntakeControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.LauncherControl;

import java.util.ArrayList;
import java.util.List;

public class Controller {

    IntakeControl intakeControl;
    LauncherControl launcherControl;

    public Controller(RobotSystems robotSystems) {
        intakeControl = robotSystems.intakeControl;
        launcherControl = robotSystems.launcherControl;
    }

    public void runCommand(CommandScript command) {
        List<Command> commandList = command.get();
        boolean completed = false;
        int index = 0;
        while (!completed) {
            Command currentCommand = commandList.get(index);
            if (!currentCommand.completed) {
                currentCommand.command.run();
                currentCommand.completed = true;
            }
            if (!currentCommand.controller.isBusy()) {
                if (index + 1 < commandList.size()) {
                    index++;

                }
                else {
                    completed = true;
                }
            }
        }

    }
}
