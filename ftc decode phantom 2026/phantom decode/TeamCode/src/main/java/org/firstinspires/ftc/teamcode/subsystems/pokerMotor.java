package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class pokerMotor {
    private final DcMotorEx pokerMotor;


    public pokerMotor(HardwareMap hardwareMap){
        pokerMotor = hardwareMap.get(DcMotorEx.class,"pokerMotor");
        pokerMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        pokerMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        pokerMotor.setPower(0);
    }

    public void roll(){
        pokerMotor.setPower(1);
    }

    public void stop(){
        pokerMotor.setPower(0);
    }
}
