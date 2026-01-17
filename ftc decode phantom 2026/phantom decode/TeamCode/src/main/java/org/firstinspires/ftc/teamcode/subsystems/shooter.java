package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.gamepad.ToggleButtonReader;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class shooter {

    private DcMotorEx shoot1;
    private DcMotorEx shoot2;

    public ToggleButtonReader shootButton;
    public ToggleButtonReader shootIntakeButton;


    public shooter(HardwareMap hardwareMap){
        shoot1 = hardwareMap.get(DcMotorEx.class,"shoot1");
        shoot2 = hardwareMap.get(DcMotorEx.class,"shoot2");
        shoot1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shoot2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shoot1.setDirection(DcMotorSimple.Direction.FORWARD);
        shoot2.setDirection(DcMotorSimple.Direction.REVERSE);
        shoot1.setPower(0);
        shoot2.setPower(0);
    }

    public void spin(double power){
        shoot1.setPower(power);
        shoot2.setPower(power);
    }

    public void stop(){
        shoot1.setPower(0);
        shoot2.setPower(0);
    }

    public void shootIntake(){
        shoot1.setPower(-0.5);
        shoot2.setPower(-0.5);
    }

}
