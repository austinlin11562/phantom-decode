package org.firstinspires.ftc.teamcode.teleop;

import com.arcrobotics.ftclib.gamepad.ButtonReader;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.subsystems.LauncherSubsystem;

@TeleOp(name="test teleop")
public class testTeleop extends LinearOpMode {
    ElapsedTime extendTime;
    ElapsedTime retractTime;
    ElapsedTime spoolTime;

    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class,"fl");
        DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class,"fr");
        DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class,"bl");
        DcMotorEx backRight = hardwareMap.get(DcMotorEx.class,"br");

        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
//        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);
//        backRight.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

//        pinpoint odo = new pinpoint(hardwareMap);

        GamepadEx driver1 = new GamepadEx(gamepad1);
//        GamepadEx driver2 = new GamepadEx(gamepad2);

        Robot.init(hardwareMap,this,true,1);
        LauncherSubsystem launcher = new LauncherSubsystem(frontLeft,frontRight,backLeft,backRight,hardwareMap);
//        DcMotorEx shooter = hardwareMap.get(DcMotorEx.class,"shoot");
//        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        CRServo poker = hardwareMap.get(CRServo.class,"poker");
        telemetry.addData("Status: ","initialized");
        telemetry.update();

        Robot.gate.open();


//        ButtonReader resetButton = new ButtonReader(driver1,GamepadKeys.Button.LEFT_BUMPER);
        ButtonReader pokerButton = new ButtonReader(driver1,GamepadKeys.Button.LEFT_BUMPER);
        ButtonReader shootButton = new ButtonReader(driver1, GamepadKeys.Button.X);
        ButtonReader shootIntakeButton = new ButtonReader(driver1, GamepadKeys.Button.B);
        ButtonReader outtakeButton = new ButtonReader(driver1, GamepadKeys.Button.RIGHT_BUMPER);
//        ButtonReader gateButton = new ButtonReader(driver1, GamepadKeys.Button.A);

        waitForStart();

        boolean shootOn = false;
        boolean shootIntakeOn = false;
        boolean gateClosed = false;

//        boolean lastY = false;
//        boolean currentY;
//        boolean lastX = false;
//        boolean currentX;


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
//            odo.update();

            double forward = driver1.getLeftY();
            double strafe = driver1.getLeftX();
            double turn = driver1.getRightX();

            //maybe
//            Pose2D pos = odo.getCurrentPose();
//            double heading1 = pos.getHeading(AngleUnit.RADIANS);g

//            double heading = odo.getCurrentHeading();
            double globalStrafe = strafe;
            //strafe*Math.cos(heading) - forward*Math.sin(heading);
            double globalForward = forward;
            //strafe*Math.sin(heading) + forward*Math.cos(heading);
//
            double movementPower = driver1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)>0.1 ? 0.4 : 0.8;
//            if (!aimButton.isDown()) {
            frontLeft.setPower((movementPower) * (globalForward + globalStrafe + turn));
            frontRight.setPower((movementPower) * (globalForward - globalStrafe - turn));
            backLeft.setPower((movementPower) * (globalForward - globalStrafe + turn));
            backRight.setPower((movementPower) * (globalForward + globalStrafe - turn));

//
//            if (aimButton.wasJustPressed()){
//                launcher.rotateToTarget(10);
//            }
//            if (aimButton.wasJustReleased()){
//                launcher.stopDriveMotors();
//            }
//            aimButton.readValue();


//            currentY = gamepad2.y;
//
//            if (currentY && lastY) {
//                Robot.poker.toggle();
//            }
//            lastY = currentY;
//            if (pokerButton.isDown()){
////                if (pokerExtended){
////                    Robot.poker.retract();
////
////                }else{
////                    Robot.poker.extend();
////                }
////                pokerExtended =!pokerExtended;
//                Robot.pokerMotor.roll();
//            }else{
//                Robot.pokerMotor.stop();
//            }
//            pokerButton.readValue();



//            currentX = gamepad1.x;
//            if(currentX && lastX){
//                shootOn = !shootOn;
//            }
//            lastX = currentX;

            double shootPower = driver1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)>0.1 ? 0.5 : 0.7;

            if (driver1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)> 0.5){
                Robot.shooter.spin(0.7);
                shootOn = true;
                if (extendTime == null){
                    extendTime = new ElapsedTime();
                }else if (extendTime.milliseconds() > 800){
                    Robot.gate.open();
                }
                retractTime = null;
            }else{
                Robot.gate.close();
                if (retractTime == null){
                    retractTime = new ElapsedTime();
                }else if (retractTime.milliseconds() > 1500){
                    Robot.shooter.stop();
                    shootOn = false;
                }
                extendTime = null;

            }

//            if (shootIntakeButton.wasJustReleased()){
//                if (!shootOn && !shootIntakeOn){
//                    Robot.shooter.shootIntake();
//                }else{
//                    Robot.shooter.stop();
//                }
//                shootIntakeOn = !shootIntakeOn;
//            }
//            shootIntakeButton.readValue();
            if (gamepad1.left_trigger > 0.1){
                if (shootOn){
                    if(spoolTime == null){
                        spoolTime = new ElapsedTime();
                    }else if(spoolTime.milliseconds() > 1500){
                        Robot.intake.roll();
                    }
                    spoolTime = null;
                }else{
                    Robot.intake.roll();
                }
            }else{
                Robot.intake.stop();
            }

            if(outtakeButton.wasJustReleased()){
                Robot.intake.unroll();
                sleep(1000);
                Robot.intake.stop();
            }
            outtakeButton.readValue();

//            if (gateButton.wasJustReleased()){
//                if (!gateClosed){
//                    Robot.gate.close();
//                }else{
//                    Robot.gate.open();
//                }
//                gateClosed = !gateClosed;
//            }
//            gateButton.readValue();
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



//            telemetry.addData("Heading (Degrees): ",Math.toDegrees(heading));
//            telemetry.addData("X (mm): ",odo.getCurrentX(DistanceUnit.MM));
//            telemetry.addData("Y (mm): ", odo.getCurrentY(DistanceUnit.MM));
//            telemetry.addData("Shooter on: ", shootOn);
//            telemetry.addData("C Current Index: ", Robot.carousel.getCurrentIndex());
//            telemetry.addData("C Current Servo Pos: ", Robot.carousel.getCurrentServoPos());
//            telemetry.addData("Intake mode? ", Robot.carousel.isIntakeMode());
//            telemetry.addData("Poker Position: ",Robot.poker.getPos());
//            boolean[] currentSlots = Robot.carousel.getSlots();
//            String inventory = "";
//            for (int i = 0; i < 3; i++) {
//                inventory += currentSlots[i] ? "1 " : "0 ";
//            }
//            telemetry.addData("Carousel Inventory", inventory.trim());
            telemetry.update();

        }
    }
}
