package org.firstinspires.ftc.teamcode.subsystems;

import android.widget.Button;

import com.arcrobotics.ftclib.gamepad.ButtonReader;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.gamepad.TriggerReader;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class carousel {

    private final Servo carouselServo;
    // 5 rotation servo, max 1800 degree range
    private int currentIndex = 0;

    private final double zeroOffset = 100.0 / 1800.0 ; //22 degrees
    private boolean intakeMode = true;
//    private boolean[] slots = {false, false, false}; //false = empty, true = full
    private int[] slots = {0,0,0}; //0 = no ball, 1 = purple, 2 = green
    private static final double STEP = 120.0 / 1800.0;
    private static final double SHOOTER_OFFSET = 60.0 / 1800.0;

    //degrees
//    private final double[] intakeAngles = {0, 120, 240};
//    private final double[] shooterAngles = {180, 300, 60};



    public carousel(HardwareMap hardwareMap){
        carouselServo = hardwareMap.get(Servo.class,"carousel");
//        carouselServo.setDirection(Servo.Direction.REVERSE);
        for (int i =0;i<3;i++){
            slots[i] = 0;
        }
    }

    public void init(){
        updateServoToCurrent();
    }



    private void updateServoToCurrent() {
        double basePos = currentIndex * STEP +zeroOffset;
        if (!intakeMode){
            basePos += SHOOTER_OFFSET;
        }
        basePos %= 1.0;

        carouselServo.setPosition(basePos);
    }



    public void rotateCW(){
            currentIndex = (currentIndex +1)%15;
            updateServoToCurrent();
    }


    /*maybe implement such that resetting carousel brings it to an index around the middle of multiples of 3 under max range of 15 (6 or 9)
    makes it so that when rotating from current to (currentIndex-1)%3 does one -120 degree turn rather than looping all the way around
    same thing vice versa for cw
     */
    public void rotateCCW(){
            currentIndex = (currentIndex +14)%15;
            updateServoToCurrent();
    }

    public void toggleMode(){
        intakeMode = !intakeMode;
        updateServoToCurrent();
    }

    public boolean isIntakeMode(){
        return intakeMode;
    }


    public boolean allSlotsEmpty(){
        for (int slot : slots){
            if (slot !=0){
                return false;
            }
        }
        return true;
    }

    public void markSlot(int color) {
        slots[currentIndex] = color;
    }

    public void clearSlot(){
        slots[currentIndex] = 0;
    }

    public int getCurrentIndex(){
        return currentIndex;
    }


    public double getCurrentServoPos(){
        return carouselServo.getPosition();
    }


    public void reset(){
        if (allSlotsEmpty()){
            currentIndex = 0;
            updateServoToCurrent();
        }
    }
}
