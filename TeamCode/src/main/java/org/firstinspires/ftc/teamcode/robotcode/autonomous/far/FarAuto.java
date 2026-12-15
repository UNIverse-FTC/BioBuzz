package org.firstinspires.ftc.teamcode.robotcode.autonomous.far;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.robotcode.autonomous.SubsystemStorage;
import org.firstinspires.ftc.teamcode.robotcode.autonomous.SuperAuto;

public class FarAuto extends SuperAuto {

    FarPaths autoPath;
    public FarAuto(SubsystemStorage subsystems) {
        super(subsystems);
        autoPath = new FarPaths();
    }

    @SuppressWarnings("DuplicateBranchesInSwitch")
    @Override
    public void update() {
        switch (pathState) {
            case (0):
                follower.follow(autoPath.path1());
                pathState++;
                break;
            case (1):
                if (!follower.isBusy()) {
                    double distance = drivetrain.calculateDistance();
                    launcher.shoot(distance);
                    intake.eject();
                    timer.reset();
                    pathState++;
                }
                break;
            case (2):
                if (timer.seconds() > 0.1) {
                    intake.stoppySloppy();
                    pathState++;
                }
                break;
            case (3):
                if (launcher.ready1 && launcher.ready2) {
                    timer.reset();
                    intake.suck();
                    pathState++;
                }
                break;
            case (4):
                if (timer.seconds() > 1) {
                    intake.stoppySloppy();
                    launcher.stop();
                    follower.follow(autoPath.path2());
                    timer.reset();
                    pathState++;
                }
                break;
            case (5):
                if (!follower.isBusy() || timer.seconds() > 2.5) {
                    intake.suck();
                    follower.follow(autoPath.path3());
                    timer.reset();
                    pathState++;
                }
                break;
            case (6):
                if (!follower.isBusy()) {
                    intake.stoppySloppy();
                    follower.follow(autoPath.path4());
                    timer.reset();
                    pathState++;
                }
                break;
            case (7):
                if (!follower.isBusy()) {
                    follower.follow(autoPath.path5());
                    pathState++;
                }
                break;
            case (8) :
                if (!follower.isBusy()) {
                    double distance = drivetrain.calculateDistance();
                    launcher.shoot(distance);
                    intake.eject();
                    timer.reset();
                    pathState++;
                }
                break;
            case (9):
                if (timer.seconds() > 0.1) {
                    intake.stoppySloppy();
                    pathState++;
                }
                break;
            case (10):
                if (launcher.ready1 && launcher.ready2) {
                    timer.reset();
                    intake.suck();
                    timer.reset();
                    pathState++;
                }
            case (11):
                if (timer.seconds() > 1) {
                    intake.stoppySloppy();
                    launcher.stop();
                    follower.follow(autoPath.path6());
                    pathState++;
                }
                break;
            case(12):
                if (!follower.isBusy()) {
                    pathState++;
                }
                break;
            case (13):
                break;
        }
    }

    @Override
    public Pose getStart() {
        return autoPath.start;
    }
}
