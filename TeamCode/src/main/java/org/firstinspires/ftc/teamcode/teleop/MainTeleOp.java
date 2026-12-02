package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Hardware;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Launcher;
import org.firstinspires.ftc.teamcode.robot.CustomOpMode;

@TeleOp(name = "TelOpV1", group = "Aquanauts")

public class MainTeleOp extends CustomOpMode {

    Hardware hardware = new Hardware();

    double slowModeMultiplier = 0.25; // Multiplier for slow mode speed
    boolean slowMode = false;
    boolean invertMode = false;


    @Override
    public void init() {
        super.init();

        hardware.init(hardwareMap);
        telemetry.addLine("Initialized, waiting for start...");
    }

    @Override
    public void start() {

    }

    @Override
    public void loop() {
        super.loop();

        double y = (invertMode ? -1 : 1)*gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;

        y = y * (slowMode ? slowModeMultiplier : 1.0);
        x = x * (slowMode ? slowModeMultiplier : 1.0);
        rx = rx * (slowMode ? slowModeMultiplier : 1.0);

        double frontLeftPower = y + x + rx;
        double backLeftPower = y - x + rx;
        double frontRightPower = y - x - rx;
        double backRightPower = y + x - rx;

        hardware.frontLeft.setPower(frontLeftPower);
        hardware.backLeft.setPower(backLeftPower);
        hardware.frontRight.setPower(frontRightPower);
        hardware.backRight.setPower(backRightPower);

        telemetry.addData("Alliance: ", currentAlliance);
        telemetry.addData("Invert Mode: ", invertMode);
        telemetry.addData("Slow Mode: ", slowMode);
        telemetry.addData("Launcher: ", robot.launcher.state);
        telemetry.addData("FLP: ", frontLeftPower);
        telemetry.addData("BLP: ", backLeftPower);
        telemetry.addData("FRP: ", frontRightPower);
        telemetry.addData("BRP: ,", backRightPower);
        telemetry.addData("LGate: ", robot.gates.gateLPos);
        telemetry.addData("RGate: ", robot.gates.gateRPos);

        //PAD 2
        if (gamepad2.aWasPressed()) {
            robot.gates.down().schedule();
        }

        if (gamepad2.yWasPressed()) {
            robot.gates.up().schedule();
        }

        if (gamepad2.rightTriggerWasPressed()) {
            robot.intake.toggle().schedule();
        }

        if (gamepad2.rightBumperWasPressed()) {
            robot.intake.reverse().schedule();
        }

        if (gamepad2.leftTriggerWasPressed()) {
            robot.launcher.toggle().schedule();
        }

        if (gamepad2.leftBumperWasPressed()) {
            robot.launcher.reverse().schedule();
        }

        //PAD 1
        if (gamepad1.rightBumperWasPressed()) {
            slowMode = !slowMode;
        }

        if (gamepad1.leftBumperWasPressed()) {
            invertMode =!invertMode;
        }
    }
}


