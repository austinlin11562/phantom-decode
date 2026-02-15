package org.firstinspires.ftc.teamcode.teleop;

import com.arcrobotics.ftclib.gamepad.ButtonReader;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.arcrobotics.ftclib.gamepad.ToggleButtonReader;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;


import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.localization.pinpoint;


@TeleOp(name = "teleop")
public class robotTeleOp extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        //init

        DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class,"fl");
        DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class,"fr");
        DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class,"bl");
        DcMotorEx backRight = hardwareMap.get(DcMotorEx.class,"br");

//        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
//        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
//        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);
//        backRight.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        pinpoint odo = new pinpoint(hardwareMap);

        GamepadEx driver1 = new GamepadEx(gamepad1);
        GamepadEx driver2 = new GamepadEx(gamepad2);

        Robot.init(hardwareMap,this,true,1);
//        Robot.poker.init(driver1);

//        DcMotorEx shooter = hardwareMap.get(DcMotorEx.class,"shoot");
//        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        CRServo poker = hardwareMap.get(CRServo.class,"poker");
        telemetry.addData("Status: ","initialized");
        telemetry.update();

        ButtonReader rotateCCWButton = new ButtonReader(driver1, GamepadKeys.Button.LEFT_BUMPER);
        ButtonReader rotateCWButton = new ButtonReader(driver1, GamepadKeys.Button.RIGHT_BUMPER);
        ButtonReader resetButton = new ButtonReader(driver1,GamepadKeys.Button.A);

        waitForStart();
//        poker.setPosition(1.0);
//        sleep(2000);
//        poker.setPosition(0.0);
//        sleep(2000);


        boolean shootOn = false;
        boolean shooterIntakeOn = false;
        boolean lastA = false;
        boolean currentA;
//        boolean lastY = false;
//        boolean currentY;
        boolean lastX = false;
        boolean currentX;

//        Robot.init(hardwareMap,this,true);

        while (opModeIsActive()){
//            double strafe = driver1.getLeftX();
//            double forward = -driver1.getLeftY();
//            double turn = driver1.getRightX();
//            double heading = Robot.pinpoint.getCurrentHeading();
//
//            //field centric
//            double globalStrafe = strafe*Math.cos(-heading) - forward*Math.sin(-heading);
//            double globalForward = strafe*Math.sin(-heading) + forward*Math.cos(-heading);
//
//            double magnitude = Math.hypot(globalStrafe,globalForward);
//            double theta = Math.toDegrees(Math.atan2(globalForward,globalStrafe));
//            double movementPower = driver1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)>0.1 ? 0.4 : 0.8;
//            Robot.mecanumDrive.drive(magnitude,theta,turn,movementPower,Robot.getVoltage());
            odo.update();
            double forward = -driver1.getLeftY();
            double strafe = -driver1.getLeftX();
            double turn = -driver1.getRightX();

            //maybe
//            Pose2D pos = odo.getCurrentPose();
//            double heading1 = pos.getHeading(AngleUnit.RADIANS);

            double heading = odo.getCurrentHeading();
            double globalStrafe = strafe;
                    //strafe*Math.cos(heading) - forward*Math.sin(heading);
            double globalForward = forward;
                    //strafe*Math.sin(heading) + forward*Math.cos(heading);
//
            double movementPower = driver1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)>0.1 ? 0.4 : 0.8;

            frontLeft.setPower((movementPower)*(globalForward + globalStrafe + turn));
            frontRight.setPower((movementPower)*(globalForward - globalStrafe - turn));
            backLeft.setPower((movementPower)*(globalForward - globalStrafe + turn));
            backRight.setPower((movementPower)*(globalForward + globalStrafe - turn));


//            if (driver2.wasJustReleased(GamepadKeys.Button.LEFT_BUMPER)){
//                Robot.carousel.rotateCCW();
//
//            }
//            if (gamepad2.b){
////                Robot.carousel.markSlotFull();
//                Robot.carousel.toggleMode();
//            }
//            if(gamepad2.right_bumper){
////                Robot.carousel.rotateCW();
//                Robot.carousel.setPos(0.333);
//            }

//            currentY = gamepad2.y;
//
//            if (currentY && lastY) {
//                Robot.poker.toggle();
//            }
////            lastY = currentY;
//            Robot.poker.toggle();
//            Robot.poker.pokerButton.readValue();



            currentA = gamepad1.a;
            currentX = gamepad1.x;
            if(currentX && lastX){
                shootOn = !shootOn;
            }
            lastX = currentX;

            if(currentA && lastA){
                shooterIntakeOn = !shooterIntakeOn;
            }
            lastA = currentA;

            if (shootOn){
                Robot.shooter.spin(1);
//            }else if (shooterIntakeOn){
//                Robot.shooter.shooterIntake();
            }else{
                Robot.shooter.stop();
            }

            if (gamepad1.left_trigger > 0.1){
                Robot.intake.roll();
            }else{
                Robot.intake.stop();
            }
//
//            if(rotateCWButton.wasJustReleased()){
//                Robot.carousel.rotateCW();
//            }
//            if(rotateCCWButton.wasJustReleased()){
//                Robot.carousel.rotateCCW();
//            }
//            if(resetButton.wasJustReleased()){
//                Robot.carousel.reset();
//            }
//
//            rotateCWButton.readValue();
//            rotateCCWButton.readValue();
//            resetButton.readValue();
//
//
//
////            telemetry.addData("Heading (Degrees): ",Math.toDegrees(heading));
////            telemetry.addData("X (mm): ",odo.getCurrentX(DistanceUnit.MM));
////            telemetry.addData("Y (mm): ", odo.getCurrentY(DistanceUnit.MM));
////            telemetry.addData("Shooter on: ", shootOn);
//            telemetry.addData("C Current Index: ", Robot.carousel.getCurrentIndex());
//            telemetry.addData("C Current Servo Pos: ", Robot.carousel.getCurrentServoPos());
//            telemetry.addData("Intake mode? ", Robot.carousel.isIntakeMode());
//            telemetry.addData("Poker Position: ",Robot.poker.getPos());
////            boolean[] currentSlots = Robot.carousel.getSlots();
////            String inventory = "";
////            for (int i = 0; i < 3; i++) {
////                inventory += currentSlots[i] ? "1 " : "0 ";
////            }
////            telemetry.addData("Carousel Inventory", inventory.trim());
//            telemetry.update();

        }
    }
}
