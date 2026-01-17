package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class turretControl {
    private Servo servo1;
    private Servo servo2;

    private final double initPos = 0.0;

    public turretControl(HardwareMap hardwareMap, Limelight3A ll){
        servo1 = hardwareMap.get(Servo.class,"turret1");
        servo2 = hardwareMap.get(Servo.class,"turret2");

    }

}
