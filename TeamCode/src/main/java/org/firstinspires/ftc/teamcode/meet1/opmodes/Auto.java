package org.firstinspires.ftc.teamcode.meet1.opmodes;

import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.*;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.meet1.autonomous.SubsystemStorage;
import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.autonomous.PathExecutor;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Intake;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Subsystem;
import org.firstinspires.ftc.teamcode.meet1.util.Debug;
import org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.Button;
import org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ToggleButton;

import java.util.List;

@Autonomous(name = "\uD83E\uDD16 Autonomous")
public class Auto extends LinearOpMode {

    Launcher launcher;
    Intake intake;
    Drivetrain drivetrain;

    public void runOpMode()
    {

        RobotHardware robotHardware = new RobotHardware(hardwareMap);


        List<Subsystem> subsystems = List.of(
                launcher = new Launcher(robotHardware),
                intake = new Intake(robotHardware),
                drivetrain = new Drivetrain(robotHardware, null)
        );
        SubsystemStorage subsystemStorage = new SubsystemStorage(intake, drivetrain, launcher);


        PathExecutor pathExecutor = new PathExecutor(robotHardware);

        Debug.init(telemetry);


        Button autoSelector = new ToggleButton(gamepad1, A);

        while (opModeInInit()){

            String autoType = "none??";


            if (autoSelector.get()) {
                autoType = "Near & Park";
            }
            else {
                autoType= "Far & Park";

            }

            Debug.telemetry.addLine("A to switch between Far and Near");
            Debug.telemetry.addLine("Selected: " + autoType);
            Debug.update();
        }

        waitForStart();
        pathExecutor.init(subsystemStorage, autoSelector);


        while (opModeIsActive()) {
            pathExecutor.update();
            Debug.update();
        }

        OpModeStorage.autonomousEndPose = pathExecutor.follower.pose();

    }





}
