package org.firstinspires.ftc.teamcode.meet1.subsystems;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.hardware.ServoEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.util.Blackboard;

public class Turret {

    private double currentLocalHeading;
    private  double targetHeading;
    private Pose targetHivePosition;

    private ServoEx turretServo;

    public Turret(RobotHardware hardware)
    {
        turretServo = hardware.turretServo;
    }
    void updateTurret()
    {
        targetHivePosition = Blackboard.currentHive;
        currentLocalHeading = turretServo.getRawPosition();

    }
    void initTurret()
    {

    }
    void AimTurret()
    {
        targetHeading = getTargetHeading(targetHivePosition, Blackboard.globalPosition);

    }

    double getTargetHeading(Pose target, Pose current)
    {
       double xDistance = current.x() - target.x();
        double yDistance = current.y() - target.y();
        double global = 0;

        if (xDistance >= 0) {
            global =  Math.atan(yDistance / xDistance);
        }
        else {
        global= Math.atan(yDistance / xDistance) + Math.PI;

        }
        return global - currentLocalHeading;
    }
}
