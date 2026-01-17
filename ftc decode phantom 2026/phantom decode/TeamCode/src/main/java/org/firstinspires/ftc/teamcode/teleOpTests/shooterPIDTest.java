package org.firstinspires.ftc.teamcode.teleOpTests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name="shooter pid")
public class shooterPIDTest extends LinearOpMode {

    double integralSum = 0;
    double Kp = 0;
    double Ki = 0;
    double Kd = 0;
    double Kf = 0;

    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx shoot1 = hardwareMap.get(DcMotorEx.class,"shoot1");
        DcMotorEx shoot2 = hardwareMap.get(DcMotorEx.class,"shoot2");
        shoot1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shoot2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);


        waitForStart();
        while(opModeIsActive()){

        }
    }
}
