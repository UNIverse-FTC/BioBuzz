package org.firstinspires.ftc.teamcode.robotcode.autonomous;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robotcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Launcher;

public class SuperAuto implements Auto {

    public Intake intake;
    public Launcher launcher;
    public Drivetrain drivetrain;

    public Follower follower;

    public ElapsedTime timer;


    public int pathState = 0;


    //NearPaths autoPath = new NearPaths();

    public SuperAuto(SubsystemStorage subsystems) {
        this.intake = subsystems.intake;
        this.launcher = subsystems.launcher;
        this.drivetrain = subsystems.drivetrain;
        follower = drivetrain.follower;
        timer = new ElapsedTime();
    }
    @Override
    public void update() {

    }

    @Override
    public Pose getStart() {
        return null;
    }
}
