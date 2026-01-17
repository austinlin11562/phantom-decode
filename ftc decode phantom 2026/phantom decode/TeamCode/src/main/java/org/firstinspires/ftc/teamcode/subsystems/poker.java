package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.gamepad.ToggleButtonReader;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class poker {
    private final Servo poker;
    private final double retractedPos = 150.0/ 1800.0;
    private final double extendedPos = 225.0 / 1800.0;
    private boolean extended = false;

//    public ToggleButtonReader pokerButton;

    public poker(HardwareMap hardwareMap){
        poker = hardwareMap.get(Servo.class,"poker");

    }

    public void init(){
        poker.setPosition(retractedPos);
        extended = false;
//        pokerButton = new ToggleButtonReader(gamepad, GamepadKeys.Button.Y);
    }
//
//    public void toggle(){
//
//        if(pokerButton.wasJustReleased()) {
//            if (extended) {
//                poker.setPosition(retractedPos);
//            } else {
//                poker.setPosition(extendedPos);
//            }
//        }
//        extended = !extended;
//    }

    public void extend(){
            poker.setPosition(extendedPos);
    }

    public void retract(){
            poker.setPosition(retractedPos);

    }


    public double getPos(){
        return poker.getPosition();
    }

}
