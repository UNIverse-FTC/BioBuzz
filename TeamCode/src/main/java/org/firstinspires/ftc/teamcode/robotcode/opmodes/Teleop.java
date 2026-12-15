package org.firstinspires.ftc.teamcode.robotcode.opmodes;

import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.A;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.B;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.DPAD_DOWN;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.DPAD_UP;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.LEFT_BUMPER;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.RIGHT_BUMPER;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.RIGHT_TRIGGER;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.X;
import static org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ButtonType.Y;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robotcode.commandsystem.CommandScript;
import org.firstinspires.ftc.teamcode.robotcode.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.robotcode.subsystems.RobotSystem;
import org.firstinspires.ftc.teamcode.robotcode.util.Debug;
import org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.Button;
import org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ContinuousButton;
import org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.MomentarySwitchButton;
import org.firstinspires.ftc.teamcode.robotcode.util.enhancedinput.ToggleButton;

import java.util.List;


@TeleOp(name="\uD83C\uDFAE TeleOp")
public class Teleop extends LinearOpMode {
    public Launcher launcher;
    public Intake intake;
    public DrivetrainControl drivetrain;
    public Button manualSpeedUp, manualSpeedDown, toggleOverride, poseReset, armShooter, speedMode, toggleAim, intakeToggle, autoToLaunch, emergencyStop, fieldCentric, ejectIntake;
    double fallBackSpeed = 2740;
    double speed = 1;

    public void runOpMode()
    {

        RobotHardware robotHardware = new RobotHardware(hardwareMap);
        Debug.init(telemetry);

        waitForStart();

        RobotSystem robotSystem = new RobotSystem(robotHardware);

        drivetrain = robotSystem.drivetrainControl;
        intake = robotSystem.intake;
        launcher = robotSystem.launcher;



        List<Button> buttons = List.of(
                manualSpeedUp = new MomentarySwitchButton(gamepad2, DPAD_UP, () -> adjustFallBackSpeed(1)),
                manualSpeedDown = new MomentarySwitchButton(gamepad2, DPAD_DOWN, () -> adjustFallBackSpeed(-1)),
                poseReset = new MomentarySwitchButton(gamepad2, A, drivetrain::resetPos),
                toggleOverride = new ToggleButton(gamepad2, RIGHT_BUMPER),
                emergencyStop = new MomentarySwitchButton(gamepad1, B, drivetrain::stopFollower),

                armShooter = new ToggleButton(gamepad2, X),
                speedMode = new ContinuousButton(gamepad1, LEFT_BUMPER, this::slowMode, this::normalMode),
                toggleAim = new MomentarySwitchButton(gamepad2, RIGHT_TRIGGER),
                intakeToggle = new ContinuousButton(gamepad1, RIGHT_TRIGGER),
                autoToLaunch = new MomentarySwitchButton(gamepad1, X, () -> drivetrain.driveToLaunch()),
//                fieldCentric = new ToggleButton(gamepad1, RIGHT_BUMPER,
//                        () -> drivetrain.toggleFieldCentric(true),
//                        () -> drivetrain.toggleFieldCentric(false)
//                ),
                ejectIntake = new ContinuousButton(gamepad1, Y)

        );

//        robotSystem.controller.runCommand(launchSequence);

        while (opModeIsActive()) {


            drivetrain.drive(
                    gamepad1.left_stick_y * speed,
                    gamepad1.left_stick_x * speed,
                    gamepad1.right_stick_x * speed * 0.7
                    );

            Debug.telemetry.addLine("Manual Speed: "  + fallBackSpeed);

            if (toggleAim.get()) {
                robotSystem.controller.runCommand(launchSequence);
                drivetrain.deactivateAim();
                intake.stoppySloppy();
                launcher.stop();
            }
            if (armShooter.get()) {
                if (toggleOverride.get()) {
                    launcher.shooterLeft.setRPM(fallBackSpeed);
                    launcher.shooterRight.setRPM(fallBackSpeed);


                    Debug.telemetry.addLine("Shooter: ARMED - MANUAL");
                }
                else {
                    launcher.shoot(drivetrain.calculateDistance());
                    Debug.telemetry.addLine("Shooter: ARMED - AUTO");
                }
            }
            else {
                launcher.stop();

                Debug.telemetry.addLine("Shooter: IDLE");
            }

            if (gamepad1.right_trigger_pressed) {
                intake.activate();
            }
            else {
                if (gamepad1.y) {
                    intake.eject();
                }
                else {
                    intake.deactivate();
                }
            }


            Debug.telemetry.addLine("Distance: " + drivetrain.calculateDistance());
            Debug.update();

            for (Button button : buttons) {
                button.update();
            }

            robotSystem.update();
         }
    }

    public void adjustFallBackSpeed(int m) {
        fallBackSpeed += m * 20;
    }

    public void slowMode() {
        speed = 0.5;
    }

    public void normalMode() {
        speed = 1;
    }
}
