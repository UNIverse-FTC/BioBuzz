package org.firstinspires.ftc.teamcode.meet1.opmodes;

import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.A;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.B;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.DPAD_DOWN;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.DPAD_UP;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.LEFT_BUMPER;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.LEFT_TRIGGER;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.RIGHT_BUMPER;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.RIGHT_TRIGGER;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.X;
import static org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ButtonType.Y;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.meet1.command.CommandScript;
import org.firstinspires.ftc.teamcode.meet1.hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.meet1.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.meet1.subsystems.RobotSystem;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.DrivetrainControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.IntakeControl;
import org.firstinspires.ftc.teamcode.meet1.subsystems.control.LauncherControl;
import org.firstinspires.ftc.teamcode.meet1.util.Debug;
import org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.Button;
import org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ContinuousButton;
import org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.MomentarySwitchButton;
import org.firstinspires.ftc.teamcode.meet1.util.enhancedinput.ToggleButton;

import java.util.List;


@TeleOp(name="\uD83C\uDFAE TeleOp")
public class Teleop extends LinearOpMode {
    public LauncherControl launcher;
    public IntakeControl intake;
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
        intake = robotSystem.intakeControl;
        launcher = robotSystem.launcherControl;

        CommandScript launchSequence = new CommandScript.Builder(robotSystem)
                .addCommand(drivetrain::activateAim)
                .addCommand(launcher::activate)
                .addPauseUntil(launcher.ready,drivetrain.aimed,drivetrain.velocityLow)
                .addCommand(intake::activate)
                .addPause(1)
                .addCommand(drivetrain::deactivateAim)
                .addCommand(launcher::stop)
                .addCommand(intake::stoppySloppy)
                .build();

        List<Button> buttons = List.of(
                manualSpeedUp = new MomentarySwitchButton(gamepad1, DPAD_UP, () -> adjustFallBackSpeed(1)),
                manualSpeedDown = new MomentarySwitchButton(gamepad1, DPAD_DOWN, () -> adjustFallBackSpeed(-1)),
                poseReset = new MomentarySwitchButton(gamepad2, A, drivetrain::resetPos),
                toggleOverride = new ToggleButton(gamepad2, RIGHT_BUMPER),
                emergencyStop = new MomentarySwitchButton(gamepad2, B, drivetrain::stopFollower),

                armShooter = new ToggleButton(gamepad1, A),
                speedMode = new ContinuousButton(gamepad1, LEFT_BUMPER, this::slowMode, this::normalMode),
                toggleAim = new MomentarySwitchButton(gamepad1, LEFT_TRIGGER),
                intakeToggle = new ContinuousButton(gamepad1, RIGHT_TRIGGER),
                autoToLaunch = new MomentarySwitchButton(gamepad1, X, () -> drivetrain.driveToLaunch()),
                fieldCentric = new ToggleButton(gamepad1, RIGHT_BUMPER,
                        () -> drivetrain.toggleFieldCentric(true),
                        () -> drivetrain.toggleFieldCentric(false)
                ),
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
