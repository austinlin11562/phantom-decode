package org.firstinspires.ftc.teamcode.teleOpTests;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class testIntake {
    private final DcMotorEx intake;


    public testIntake(HardwareMap hardwareMap){
        intake = hardwareMap.get(DcMotorEx.class,"intake");
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setPower(0);
    }

    public void roll(){
        intake.setPower(1);
    }

    public void stop(){
        intake.setPower(0);
    }
}
