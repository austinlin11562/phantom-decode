package org.firstinspires.ftc.teamcode.localization;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

@TeleOp(name="pinpointTestOp")
public class pinpointTestOp extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {

        //placeholders
        double xOffset =0;
        double yOffset =0;
        Servo test = hardwareMap.get(Servo.class,"servo");
        DcMotorEx shooter = hardwareMap.get(DcMotorEx.class, "shoot");
        GoBildaPinpointDriver odo = hardwareMap.get(GoBildaPinpointDriver.class,"odo");
        odo.setOffsets(xOffset,yOffset, DistanceUnit.MM);
        odo.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        //x pod should increase when moving forward, y pod should increase when moving left
        odo.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        odo.resetPosAndIMU();

        // if heading fluctuates while stationary
//        odo.recalibrateIMU();

//        Pose2D startPos = new Pose2D(DistanceUnit.MM, 0,0,AngleUnit.RADIANS,0);
//        odo.setPosition(startPos);
        telemetry.addData("Status: ", "initialized");
        telemetry.update();

        test.setPosition(0);
        waitForStart();

        while(opModeIsActive()){
            Pose2D pos = odo.getPosition();
            telemetry.addData("X:",odo.getPosX(DistanceUnit.MM));
            telemetry.addData("Y:",odo.getPosY(DistanceUnit.MM));
            telemetry.addData("Angle:",odo.getHeading(AngleUnit.RADIANS));
            telemetry.update();
            odo.update();

            if(gamepad1.a){
                odo.resetPosAndIMU();
            }
        }
    }
}
