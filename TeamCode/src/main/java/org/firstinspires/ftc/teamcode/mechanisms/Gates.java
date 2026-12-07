package org.firstinspires.ftc.teamcode.mechanisms;

import org.firstinspires.ftc.teamcode.robot.Robot;

//Ivy
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.commands.Commands.*;

//Hardware
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

public class Gates {

    //Declarations
    private final Servo gateL, gateR;
    public double gateRPos = 0, gateLPos = 0;

    public Gates(Robot robot) {
        gateL = robot.hardwareMap.get(Servo.class, "gateL");
        gateR = robot.hardwareMap.get(Servo.class, "gateR");
        gateR.setDirection(Servo.Direction.REVERSE);

    }

    //States
    public enum State {UP, DOWN}
    public State state = State.DOWN;

    //Commands
    public Command up() {return instant(() -> state= State.UP).requiring(gateR, gateL);};
    public Command down() {return instant(() -> state= State.DOWN).requiring(gateR, gateL);};
    public Command toggle(){return conditional(() -> state == State.UP, down(), up()).requiring(gateR, gateL);};

    //Main Loop
    public Command loop() {
        return infinite(() -> {
            switch(state){
                case UP:
                    gateR.setPosition(0.5);
                    //gateL.setPosition(0.5);
                    break;
                case DOWN:
                    gateR.setPosition(Servo.MAX_POSITION);
                    gateL.setPosition(Servo.MIN_POSITION);
                    break;
            }
        });
    }
}


