package org.firstinspires.ftc.teamcode.robotcode.util;

import com.seattlesolvers.solverslib.command.Robot;

import org.firstinspires.ftc.teamcode.robotcode.commandsystem.CommandScript;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.RobotSystem;



public class StaticCommands {
    private static RobotSystem robotSystem;

    private static Intake intake;
    private static Launcher launcher;
    private static Drivetrain drivetrain;
    public StaticCommands(RobotSystem robotSystem) {
        StaticCommands.robotSystem = robotSystem;
        drivetrain = StaticCommands.robotSystem.drivetrain;
        launcher = StaticCommands.robotSystem.launcher;
        intake = StaticCommands.robotSystem.intake;

    }

    public static CommandScript launchSequence() {
        return new CommandScript.Builder(robotSystem)
                .addCommand(drivetrain::activateAim)
                .addCommand(intake::eject)
                .addCommand(launcher::activate)
                .addPause(0.02)
                .addCommand(intake::stop)
                .addPauseUntil(launcher.ready,drivetrain.aimed)
                .addCommand(intake::activate)
                .addPause(0.005)
                .addCommand(intake::stop)
                .addPause(0.7)
                .addCommand(intake::activate)
                .addPause(0.5)
                .addCommand(drivetrain::deactivateAim)
                .addCommand(launcher::stop)
                .addCommand(intake::stop)
                .build();
    }
}
