package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Gate {

    private final Servo gateServo;

    private final double closedPos = 0.0/1800.0;
    private final double openPos = 125.0/1800.0;

    public Gate(HardwareMap hardwareMap){
        gateServo = hardwareMap.get(Servo.class,"gate");
        gateServo.setPosition(openPos);
    }

    public void close(){
        gateServo.setPosition(closedPos);
    }
    public void open(){
        gateServo.setPosition(openPos);
    }
}
