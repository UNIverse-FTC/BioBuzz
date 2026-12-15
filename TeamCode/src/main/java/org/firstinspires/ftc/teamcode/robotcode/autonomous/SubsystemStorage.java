package org.firstinspires.ftc.teamcode.robotcode.autonomous;

import org.firstinspires.ftc.teamcode.robotcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Launcher;

public class SubsystemStorage {
    Intake intake;
    Drivetrain drivetrain;
    Launcher launcher;

    public SubsystemStorage(Intake intake, Drivetrain drivetrain, Launcher launcher) {
        this.intake = intake;
        this.drivetrain = drivetrain;
        this.launcher = launcher;
    }

}
