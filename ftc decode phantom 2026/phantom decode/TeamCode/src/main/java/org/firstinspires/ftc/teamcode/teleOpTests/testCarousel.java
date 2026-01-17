package org.firstinspires.ftc.teamcode.teleOpTests;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class testCarousel {

    private CRServo carousel;

    //clockwise order, index 0 is shooter
    int[] carrier = {0,0,0};


    public void init(HardwareMap hwMap){
        carousel = hwMap.get(CRServo.class,"carousel");
    }

    public void rotateCW(){
        int lastPosition = carrier[2];
        carrier[2] = carrier[1];
        carrier[1] = carrier[0];
        carrier[0] = lastPosition;
    }

    public void rotateCCW(){
        int lastPosition = carrier[2];
        carrier[2] = carrier[1];
        carrier[1] = carrier[0];
        carrier[0] = lastPosition;
    }
}
