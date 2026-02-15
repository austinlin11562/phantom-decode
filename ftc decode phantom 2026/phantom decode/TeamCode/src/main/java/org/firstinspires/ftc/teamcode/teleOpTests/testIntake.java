package org.firstinspires.ftc.teamcode.teleOpTests;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class testIntake {
    private final DcMotorEx intake;
    private final DcMotorEx innerIntake;


    public testIntake(HardwareMap hardwareMap){
        intake = hardwareMap.get(DcMotorEx.class,"intake");
        innerIntake = hardwareMap.get(DcMotorEx.class, "intake2");
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        innerIntake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setPower(0);
    }

    public void roll(){
        intake.setPower(0.7);
        innerIntake.setPower(0.7);
    }

    public void unroll(){
        intake.setPower(-0.25);
        innerIntake.setPower(-0.25);
    }

    public void stop(){
        intake.setPower(0);
        innerIntake.setPower(0);
    }
}
