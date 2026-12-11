package org.firstinspires.ftc.teamcode.meet1.command;

import org.firstinspires.ftc.teamcode.meet1.subsystems.RobotSystems;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.IntakeControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.LauncherControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.UtilControl;
import org.firstinspires.ftc.teamcode.meet1.util.Debug;

import java.util.ArrayList;
import java.util.List;

public class Controller {

    IntakeControl intakeControl;
    LauncherControl launcherControl;
    UtilControl utilControl;

    public Controller(RobotSystems robotSystems) {
        intakeControl = robotSystems.intakeControl;
        launcherControl = robotSystems.launcherControl;
        utilControl = robotSystems.utilControl;
    }

    public void runCommand(CommandScript command) {
        List<Command> commandList = command.get();
        boolean completed = false;
        int index = 0;
        while (!completed) {
            Debug.telemetry.addLine("Index " + index);
            Debug.telemetry.addLine("Length " + commandList.size());

            Command currentCommand = commandList.get(index);
            Debug.telemetry.addLine("Busy?" + currentCommand.controller.isBusy());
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
            intakeControl.update();
            utilControl.update();
            launcherControl.update();
            Debug.update();
        }

    }
}
