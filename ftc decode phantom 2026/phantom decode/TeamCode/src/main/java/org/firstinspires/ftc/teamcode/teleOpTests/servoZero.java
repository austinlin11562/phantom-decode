package org.firstinspires.ftc.teamcode.teleOpTests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="servo zero")
public class servoZero extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        Servo servo = hardwareMap.get(Servo.class,"servo");
        servo.setPosition(0);
        waitForStart();
        while(opModeIsActive()){

            if (gamepad1.a){
                servo.setPosition(210.0/1800.0);
            }

            if (gamepad1.b){
                servo.setPosition(0.0);
            }
            telemetry.addData("Servo pos: ",servo.getPosition());
            telemetry.update();
        }
    }
}
