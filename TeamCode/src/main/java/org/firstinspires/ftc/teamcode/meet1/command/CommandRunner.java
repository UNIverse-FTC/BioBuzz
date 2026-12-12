package org.firstinspires.ftc.teamcode.meet1.command;

import com.qualcomm.robotcore.util.RobotLog;

import org.firstinspires.ftc.teamcode.meet1.subsystems.RobotSystem;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.WaitControl;
import org.firstinspires.ftc.teamcode.meet1.util.Debug;

import java.util.List;

public class CommandRunner {

    RobotSystem robotSystems;
    public CommandRunner(RobotSystem robotSystems) {
        this.robotSystems = robotSystems;

    }

    private void reset(List<Command> commands) {
        for (Command command : commands) {
            command.completed = false;
        }
    }

    public void runCommand(CommandScript command) {
        List<Command> commandList = command.get();
        reset(commandList);
        boolean completed = false;
        int index = 0;
        while (!completed) {

            robotSystems.update();
            Debug.update();

            RobotLog.aa("Command", "Index " + index);
            Debug.telemetry.addLine("Index " + index);


            Command currentCommand = commandList.get(index);

            if (!currentCommand.completed) {
                currentCommand.command.run();
                currentCommand.completed = true;

            }
            if (currentCommand.controller instanceof WaitControl) {
                WaitControl waitControl = ((WaitControl) currentCommand.controller);
                RobotLog.aa("Command", "wait called");
                RobotLog.aa("Command", "untilMode" + waitControl.untilMode);


                if (waitControl.getBusy()) {
                    RobotLog.aa("Command", "wait BUSY");
                    continue;
                }
            }

            if (index + 1 < commandList.size()) {
                index++;

            }
            else {
                completed = true;
            }



        }

    }
}
