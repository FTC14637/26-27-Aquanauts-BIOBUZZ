package org.firstinspires.ftc.teamcode.robot;

//Ivy
import com.pedropathing.ivy.Scheduler;

//FTC
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

//Alliance
import com.qualcomm.robotcore.hardware.ColorSensor;

public class CustomOpMode extends OpMode {

    protected Robot robot;
    public static Alliance currentAlliance;

    @Override
    public void init(){
        robot = new Robot(this);

        currentAlliance = Alliance.fromSensor(robot.hardwareMap.get(ColorSensor.class, "colorSensor"));

        telemetry.addData("Alliance:", currentAlliance);

        Scheduler.reset();

        Scheduler.schedule(
                robot.intake.loop(),
                robot.launcher.loop(),
                robot.gates.loop()
        );

        Scheduler.execute();
    }

    @Override
    public void init_loop() {

        if (gamepad1.bWasPressed()) {currentAlliance=Alliance.RED; telemetry.addData("Override alliance:", currentAlliance);}
        if (gamepad1.xWasPressed()) {currentAlliance=Alliance.BLUE; telemetry.addData("Override alliance:", currentAlliance);}

        robot.telemetry.update();
    }

    @Override
    public void loop() {
        Scheduler.execute();
        robot.telemetry.update();
    }

}