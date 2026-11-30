package org.firstinspires.ftc.teamcode.mechanisms;
//package org.firstinspires.ftc.teamcode.configurables;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.robot.Robot;
import com.bylazar.configurables.annotations.Configurable;

//Ivy
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.commands.Commands.*;

//Hardware
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

//The launcher on the back of the robot.
@Configurable
public class Launcher {

    //------------------Configuration------------------//
    private static int targetVelocity = 2000; // Target velocity for the motors
    private static int tolerance = 100; // Tolerance for the target velocity allowed for launch
    private static int inTime = 250; //(milliseconds) How long the launcher must be within the target velocity tolerance to launch returns to IDLE with no input
    //------------------------------------------------//

    //Declarations
    private final DcMotorEx launcherFlyWheel;
    //private final Servo gate;
    private final ElapsedTime timer = new ElapsedTime();
    public Launcher(Robot robot) {
        launcherFlyWheel = robot.hardwareMap.get(DcMotorEx.class, "launcherFlyWheel");
        launcherFlyWheel.setDirection(DcMotorEx.Direction.REVERSE);
        launcherFlyWheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        launcherFlyWheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    //States
    public enum State {OFF, SPINNING_UP, READY, ON, REVERSE}
    public State state = State.OFF;

    //Commands
    public Command launcherToggle() {
        return Command.build()
                .setExecute(() -> {
                    if (state == State.OFF) {
                        state = State.ON;
                        launcherFlyWheel.setVelocity(targetVelocity);
                    } else if (state == State.ON) {
                        launcherFlyWheel.setPower(0);
                        state = State.OFF;
                    }
                })
                .setDone(() -> state == State.ON || state == State.OFF)
                .requiring(launcherFlyWheel)
                .setPriority(2);
    }

    public Command launcherOn() {
        return Command.build()
                .setExecute(() -> {
                    if (state == State.OFF) {
                        state = State.ON;
                        launcherFlyWheel.setVelocity(targetVelocity);
                    }
                })
                .setDone(() -> state == State.ON)
                .requiring(launcherFlyWheel)
                .setPriority(2);
    }

    public Command launcherOff() {
        return Command.build()
                .setExecute(() -> {
                    if (state == State.ON) {
                        state = State.OFF;
                        launcherFlyWheel.setPower(0);
                    }
                })
                .setDone(() -> state == State.OFF)
                .requiring(launcherFlyWheel)
                .setPriority(2);
    }
}