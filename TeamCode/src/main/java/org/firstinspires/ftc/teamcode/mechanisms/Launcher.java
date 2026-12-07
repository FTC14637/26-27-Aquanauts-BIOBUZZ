package org.firstinspires.ftc.teamcode.mechanisms;

import org.firstinspires.ftc.teamcode.robot.Robot;

//Ivy
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.commands.Commands.*;

//Panels
import com.bylazar.configurables.annotations.Configurable;

//Hardware
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;


//The launcher on the back of the robot.
@Configurable
public class Launcher {

    //------------------Configuration------------------//
    private static int targetVelocity = 2000; // Target velocity for the motors
    private static int tolerance = 100; // Tolerance for the target velocity allowed for launch
    //------------------------------------------------//

    //Declarations
    public final DcMotorEx launcherFlyWheel;
    public Launcher(Robot robot) {
        launcherFlyWheel = robot.hardwareMap.get(DcMotorEx.class, "launcherFlyWheel");
        launcherFlyWheel.setDirection(DcMotorEx.Direction.REVERSE);
        launcherFlyWheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        launcherFlyWheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    //States
    public enum State {OFF, ON, REVERSE}
    public State state = State.OFF;

    //Commands
    public Command on() {return instant(() -> state= State.ON).requiring(launcherFlyWheel);};
    public Command off() {return instant(() -> state= State.OFF).requiring(launcherFlyWheel);};
    public Command toggle(){return conditional(() -> state == State.ON, off(), on()).requiring(launcherFlyWheel);};

    public Command reverse() {return instant(() -> state= State.REVERSE).requiring(launcherFlyWheel);};
    public Command reverseToggle() {return conditional(() -> state == State.REVERSE, off(), reverse()).requiring(launcherFlyWheel);};
    public Command waitUntilReady() {return waitUntil(() -> Math.abs(launcherFlyWheel.getVelocity() - targetVelocity) <=  tolerance).requiring(launcherFlyWheel);};

    //Main Loop
    public Command loop() {
        return infinite(() -> {
            switch(state){
                case ON:
                    launcherFlyWheel.setVelocity(targetVelocity);
                    break;
                case OFF:
                    launcherFlyWheel.setPower(0);
                    break;
                case REVERSE:
                    launcherFlyWheel.setVelocity(-1000);
                    break;
            }
        });
    }
}