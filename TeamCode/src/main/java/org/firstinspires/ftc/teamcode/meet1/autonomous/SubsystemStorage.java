package org.firstinspires.ftc.teamcode.meet1.autonomous;

import org.firstinspires.ftc.teamcode.meet1.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Intake;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Launcher;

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
