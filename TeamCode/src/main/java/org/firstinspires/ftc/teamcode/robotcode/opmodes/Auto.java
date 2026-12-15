package org.firstinspires.ftc.teamcode.robotcode.opmodes;

import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.*;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.robotcode.autonomous.SubsystemStorage;
import org.firstinspires.ftc.teamcode.robotcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.robotcode.autonomous.PathExecutor;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.Subsystem;
import org.firstinspires.ftc.teamcode.robotcode.util.Debug;
import org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.Button;
import org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ToggleButton;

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
                drivetrain = new Drivetrain(robotHardware)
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
