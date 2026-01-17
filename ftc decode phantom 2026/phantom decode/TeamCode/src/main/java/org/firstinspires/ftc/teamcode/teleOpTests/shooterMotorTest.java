package org.firstinspires.ftc.teamcode.teleOpTests;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.gamepad.ToggleButtonReader;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.jetbrains.annotations.TestOnly;

public class shooterMotorTest {

    private DcMotorEx shoot1;
    private DcMotorEx shoot2;
    public ToggleButtonReader shootButton;

    private boolean isOn = false;

    public shooterMotorTest(HardwareMap hardwareMap){
        shoot1 = hardwareMap.get(DcMotorEx.class,"shoot1");
        shoot2 = hardwareMap.get(DcMotorEx.class,"shoot2");
        shoot1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shoot2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shoot1.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void init(GamepadEx gamepad){
        turnOff();
        shootButton = new ToggleButtonReader(gamepad, GamepadKeys.Button.A);
        isOn = false;
    }

    public void toggle(){
        if (shootButton.wasJustReleased()){
            if (isOn){
                turnOn();
            }else{
                turnOff();
            }
        }
        isOn = !isOn;
    }

    public void turnOn(){
        shoot1.setPower(1);
        shoot2.setPower(1);
    }

    public void turnOff(){
        shoot1.setPower(0);
        shoot2.setPower(0);
    }

    public boolean getMode(){
        return isOn;
    }



}
