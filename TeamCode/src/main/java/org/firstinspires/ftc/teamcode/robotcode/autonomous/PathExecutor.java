package org.firstinspires.ftc.teamcode.robotcode.autonomous;

import com.pedropathing.follower.Follower;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.robotcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.robotcode.autonomous.far.FarAuto;
import org.firstinspires.ftc.teamcode.robotcode.autonomous.far.FarPaths;
import org.firstinspires.ftc.teamcode.robotcode.autonomous.near.NearAuto;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.Button;

public class PathExecutor {
    public Follower follower;
    private FarPaths paths;
    private int pathState = 0;

    private HardwareMap hardwareMap;
    private LinearOpMode opMode;

    private Timer launchTimer;

    private Intake intake;
    private Drivetrain drivetrain;
    private Launcher launcher;
    private Auto auto;

    public PathExecutor(RobotHardware robotHardware) {
        this.hardwareMap = robotHardware.hardwareMap;
    }
    public void init(SubsystemStorage subsystems, Button auto) {


        if (auto.get()) {
            this.auto = new NearAuto(subsystems);
        }
        else {
            this.auto = new FarAuto(subsystems);
        }
        this.launcher = subsystems.launcher;
        this.drivetrain = subsystems.drivetrain;
        this.intake = subsystems.intake;

        follower = drivetrain.follower;
        follower.setPose(this.auto.getStart());
    }

    public void update() {
        auto.update();
        drivetrain.update();
        intake.update();
        launcher.update();
    }
}
