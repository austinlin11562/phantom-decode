package org.firstinspires.ftc.teamcode.teleOpTests;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.poker;

@TeleOp(name="poker test")
public class pokerTest extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        poker pokerObj = new poker(hardwareMap);
        GamepadEx driver1 = new GamepadEx(gamepad1);
//        pokerObj.init(driver1);

        waitForStart();
        while(opModeIsActive()){
//            pokerObj.toggle();
//            pokerObj.pokerButton.readValue();

            telemetry.addData("Poker position: ", pokerObj.getPos());
            telemetry.update();
        }
    }
}
