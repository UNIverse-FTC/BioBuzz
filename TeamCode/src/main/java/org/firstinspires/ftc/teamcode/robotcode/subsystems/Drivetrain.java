package org.firstinspires.ftc.teamcode.robotcode.subsystems;

import com.pedropathing.api.Paths;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;

import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;

import org.firstinspires.ftc.teamcode.robotcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.robotcode.opmodes.OpModeStorage;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.control.State;
import org.firstinspires.ftc.teamcode.robotcode.util.Blackboard;
import org.firstinspires.ftc.teamcode.robotcode.util.Constants;
import org.firstinspires.ftc.teamcode.robotcode.util.Debug;

public class Drivetrain extends Subsystem {

    public State velocityLow = new State();
    public final  MecanumDrive driveTrain;
    public Follower follower;
    protected Pose robotPosition;

    private double returnHeading = 0.0;

    public static double xDistance;
    public static double yDistance;


    private boolean fieldCentric = false;

    private DrivePowers drivePowers;


    Pose hivePosition;

    private double forward, lateral, turn;
    public Drivetrain(RobotHardware hardware) {

        driveTrain = hardware.mecanum;
        aimPID = hardware.aimPID;

        headingPID = hardware.headingPID;

        follower = org.firstinspires.ftc.teamcode.pedro.Constants.create(hardware.hardwareMap);
        follower.setPose(OpModeStorage.autonomousEndPose);
    }


    public  void drive(double forward, double lateral, double turn)
    {
        this.forward = forward;
        this.lateral = lateral;
        this.turn = turn;
    }

    @Override
    public void update() {

        follower.update();
        robotPosition = follower.pose();
        Blackboard.globalPosition = follower.pose();
        Blackboard.globalHeading = robotPosition.heading();
        Blackboard.currentHive = hivePosition;


        if (!follower.isBusy()) {
            if (fieldCentric) {
                drivePowers = ManualDrive.fieldCentric(lateral, -forward, -turn, robotPosition.heading());

            } else {
                drivePowers = new DrivePowers(-forward, -lateral, -turn);
            }
            Debug.updateRobot(robotPosition);
            Debug.panelsTelemetry.addData("Robot Heading", Math.round(Math.toDegrees(robotPosition.heading())));
            Debug.panelsTelemetry.addData("Return Heading", Math.round(Math.toDegrees(returnHeading)));


            Debug.updateActiveHive(hivePosition);
            Blackboard.globalDistance = calculateDistance();

            if (Math.hypot(follower.velocity().vx, follower.velocity().vy) < 1) {
                velocityLow.set(true);
            } else {
                velocityLow.set(false);
            }
        }
    }

    public double calculateDistance () {
        return Math.hypot(xDistance, yDistance);
    }

    public void resetPos () {
        follower.setPose(new Pose(56, 8, Math.toRadians(90)));
    }

    public void driveToLaunch () {
        Pose poseTo;
        if (robotPosition.y() > 70) {
            poseTo = Constants.Poses.RED_NORTH;
        } else {
            poseTo = Constants.Poses.RED_SOUTH;
        }
        follower.follow(createPath(poseTo));
    }

    public void stopFollower () {
        follower.stop();
    }

    public void toggleFieldCentric ( boolean toggle){
        fieldCentric = toggle;
    }

    private Path createPath (Pose target){
        return Paths.line(robotPosition, target).linear(robotPosition, target);
    }



}
