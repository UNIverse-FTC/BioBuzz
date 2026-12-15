package org.firstinspires.ftc.teamcode.meet3.subsystems;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoExGroup;

import org.firstinspires.ftc.teamcode.meet3.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet3.util.Blackboard;

public class Turret {

    private double currentLocalHeading;
    private  double targetHeading;
    private Pose targetHivePosition;
    private  Pose turretTarget;
    private Follower follower;
    private final ServoExGroup turretServo;

    public Turret(RobotHardware hardware, Follower follower)
    {
        ServoEx right = hardware.turretServoRight;
        ServoEx left = hardware.turretServoLeft;
        turretServo = new ServoExGroup(right, left);
        turretServo.setInverted(true);
    }
    public void update()
    {
        targetHivePosition = Blackboard.currentHive;
        Pose relativeHivePosition = new Pose(Blackboard.globalPosition.x() - targetHivePosition.x(), Blackboard.globalPosition.y() - targetHivePosition.x());
       // Pose adjustment = new Pose(())
        currentLocalHeading = turretServo.getRawPosition() * 300;
        Blackboard.turretLocalHeading = currentLocalHeading;

    }

    void AimTurret()
    {
        targetHeading = getTargetHeading(turretTarget, Blackboard.globalPosition);
        targetHeading = Math.toDegrees(targetHeading);
        turretServo.set(targetHeading/300);
    }
    double flightTime(double launchAngle, double initialVelocity, double targetHeight)
    {
        //height of the hive center is 5 feet
        //gravitational constant in feet is 32 m/second^2
        double vy = initialVelocity * Math.sin(launchAngle);
        double vySquared = vy*vy;


       double numerator = vy +  Math.sqrt(vySquared - 320);
        //320 is 2 * gravity * delta y (5 ft. landing height - 0 ft. starting height)
        return numerator/32;
    }
    double getTargetHeading(Pose target, Pose current)
    {
        double xDistance = current.x() - target.x();
        double yDistance = current.y() - target.y();

        return Math.atan2(xDistance, yDistance);
    }
}
