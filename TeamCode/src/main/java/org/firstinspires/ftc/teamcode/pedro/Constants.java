package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.ThreeWheelIMUConfig;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.pedropathing.revhub.localizers.RevHubIMU;//added this
import com.pedropathing.revhub.localizers.ThreeWheelIMUConfig.*;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;

public class Constants {

    public static Follower create(HardwareMap h) {
        return null;
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(
            c -> {
                c.frontRightName.set("frontRight");
                c.frontLeftName.set("frontLeft");
                c.backRightName.set("backRight");
                c.backLeftName.set("backLeft");

                c.frontRightDirection.set(DcMotor.Direction.FORWARD);
                c.frontLeftDirection.set(DcMotor.Direction.REVERSE);
                c.backLeftDirection.set(DcMotor.Direction.REVERSE);
                c.backRightDirection.set(DcMotor.Direction.FORWARD);
            }
    );

    public static ThreeWheelIMUConfig localizerConfig = new ThreeWheelIMUConfig(c -> {
        c.leftEncoderName.set("frontLeft");
        c.rightEncoderName.set("frontRight");
        c.strafeEncoderName.set("backLeft");
        c.imuName.set("imu");
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD
        )));
        c.leftPodY.set(7.030326845796827);
        c.rightPodY.set(-7.808820812340369);
        c.strafePodX.set(-3.672022531451939);
        c.forwardTicksToInches.set(4.93584445238573E-4);
        c.strafeTicksToInches.set(4.181416278995608E-4);
        c.turnTicksToRadians.set(5.105553887420053E-4);
        c.leftEncoderDirection.set(Encoder.FORWARD);
        c.rightEncoderDirection.set(Encoder.FORWARD);
        c.strafeEncoderDirection.set(Encoder.FORWARD);
    });
}