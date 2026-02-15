package org.firstinspires.ftc.teamcode.teleop;

import android.provider.Settings;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.gamepad.ButtonReader;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.CoordinateSystem;
import com.pedropathing.geometry.Pose;
import com.pedropathing.math.MathFunctions;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.pedropathing.control.PIDFController;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.subsystems.LauncherSubsystem;

@Configurable
@TeleOp(name="red tele")
public class redTele extends LinearOpMode {
    ElapsedTime extendTime;
    ElapsedTime retractTime;
    ElapsedTime spoolTime;

    TelemetryManager pt = PanelsTelemetry.INSTANCE.getTelemetry();
//    Follower follower;
    PIDFController controller;

    Limelight3A ll;
    public static int TARGET_TAG_ID = 24; //24 red, 20 blue
    public static double kP = 0.6;
    public static double kI = 0;
    public static double kD = 0.02;
    public static double kF = 0;

    @Override
    public void runOpMode() throws InterruptedException {
//        follower = Constants.createFollower(hardwareMap);
        controller = new PIDFController(new PIDFCoefficients(kP,kI,kD,kF));

//        DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class,"fl");
//        DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class,"fr");
//        DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class,"bl");
//        DcMotorEx backRight = hardwareMap.get(DcMotorEx.class,"br");
//
//        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
//        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
////        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);
////        backRight.setDirection(DcMotorSimple.Direction.REVERSE);
//
//        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

//        pinpoint odo = new pinpoint(hardwareMap);

        ll = hardwareMap.get(Limelight3A.class, "limelight");
        ll.pipelineSwitch(0);
        ll.start();

        GamepadEx driver1 = new GamepadEx(gamepad1);
//        GamepadEx driver2 = new GamepadEx(gamepad2);

        Robot.init(hardwareMap,this,true,1);
//        LauncherSubsystem launcher = new LauncherSubsystem(frontLeft,frontRight,backLeft,backRight,hardwareMap);
//        DcMotorEx shooter = hardwareMap.get(DcMotorEx.class,"shoot");
//        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        CRServo poker = hardwareMap.get(CRServo.class,"poker");
        telemetry.addData("Status: ","initialized");
        telemetry.update();

        Robot.gate.open();


//        ButtonReader resetButton = new ButtonReader(driver1,GamepadKeys.Button.LEFT_BUMPER);
        ButtonReader pokerButton = new ButtonReader(driver1, GamepadKeys.Button.LEFT_BUMPER);
        ButtonReader shootButton = new ButtonReader(driver1, GamepadKeys.Button.X);
        ButtonReader toggleShoot = new ButtonReader(driver1, GamepadKeys.Button.B);
        ButtonReader outtakeButton = new ButtonReader(driver1, GamepadKeys.Button.RIGHT_BUMPER);
//        ButtonReader gateButton = new ButtonReader(driver1, GamepadKeys.Button.A);

        waitForStart();

        boolean shortOn = false;
//        boolean lastY = false;
//        boolean currentY;
//        boolean lastX = false;
//        boolean currentX;
        Robot.follower.setPose(new Pose(56,8,Math.toRadians(90)));
        Robot.follower.startTeleopDrive();

        Pose targetGoal = new Pose(144,144,Math.toRadians(0));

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
//            double forward = driver1.getLeftY();
//            double strafe = driver1.getLeftX();
//            double turn = driver1.getRightX();
//
//            //maybe
////            Pose2D pos = odo.getCurrentPose();
////            double heading1 = pos.getHeading(AngleUnit.RADIANS);g
//
////            double heading = odo.getCurrentHeading();
//            double globalStrafe = strafe;
//            //strafe*Math.cos(heading) - forward*Math.sin(heading);
//            double globalForward = forward;
            //strafe*Math.sin(heading) + forward*Math.cos(heading);
//
            double movementPower = driver1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)>0.1 ? 0.4 : 0.8;

            Pose fp = Robot.follower.getPose();
            double headingGoal = Math.toRadians(0);

            LLResult res = ll.getLatestResult();
            if (res != null && res.isValid()){
                for(LLResultTypes.FiducialResult fiducial : res.getFiducialResults()){
                    if (fiducial.getFiducialId() == TARGET_TAG_ID){
                        Pose3D tagPose = fiducial.getTargetPoseCameraSpace();

                        double tagXCamera = tagPose.getPosition().x * 39.3701; // meters to inches
                        double tagZCamera = tagPose.getPosition().z * 39.3701;

                        double angleCamSpace = Math.atan2(tagXCamera, tagZCamera);

                        double cameraOffset = Math.toRadians(-90);
                        double angleRobotSpace = angleCamSpace + cameraOffset;
                        double angleFieldSpace = angleRobotSpace +fp.getHeading();

                        headingGoal = angleFieldSpace + Math.toRadians(90);
                        while (headingGoal > Math.PI) headingGoal -= 2 * Math.PI;
                        while (headingGoal < -Math.PI) headingGoal += 2 * Math.PI;

                        pt.addData("Angle (camera deg): ", Math.toDegrees(angleCamSpace));
                        pt.addData("Angle (robot deg): ", Math.toDegrees(angleRobotSpace));
                        pt.addData("Angle (field deg): ", Math.toDegrees(angleFieldSpace));
                        pt.addData("Desired Heading (deg): ", Math.toDegrees(headingGoal));
                        pt.addData("Current Heading (deg): ", Math.toDegrees(fp.getHeading()));
                        pt.addData("Heading Error (deg): ", Math.toDegrees(headingGoal - fp.getHeading()));
                        break;
                    }
                }
            }


//
//            double dy = fp.getY() - targetGoal.getY();
////            double dx = fp.getX() - targetGoal.getX();
//
//            headingGoal += Math.toRadians(90);
            double headingErr = MathFunctions.getTurnDirection(fp.getHeading(), headingGoal) * MathFunctions.getSmallestAngleDifference(fp.getHeading(),headingGoal);

            controller.updateError(headingErr);

            Robot.follower.setTeleOpDrive(movementPower* driver1.getLeftY(),-movementPower* driver1.getLeftX(),(driver1.isDown(GamepadKeys.Button.RIGHT_STICK_BUTTON) ? controller.run() :-movementPower* driver1.getRightX()),true);
//            if (!aimButton.isDown()) {
//            frontLeft.setPower((movementPower) * (globalForward + globalStrafe + turn));
//            frontRight.setPower((movementPower) * (globalForward - globalStrafe - turn));
//            backLeft.setPower((movementPower) * (globalForward - globalStrafe + turn));
//            backRight.setPower((movementPower) * (globalForward + globalStrafe - turn));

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
            if (toggleShoot.wasJustReleased()){
                shortOn = !shortOn;
            }
            toggleShoot.readValue();

            if (driver1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER)> 0.5) {
                Robot.shooter.spin(1);
                if (extendTime == null) {
                    extendTime = new ElapsedTime();
                }else if (extendTime.milliseconds() > 400){
                    Robot.shooter.spin(shortOn ? 0.45 : 0.65);
                }if (extendTime != null && extendTime.milliseconds() > 1400){
                    Robot.gate.open();
                }
                retractTime = null;
            }else{
                Robot.gate.close();
                if (retractTime == null){
                    retractTime = new ElapsedTime();
                }else if (retractTime.milliseconds() > 1500){
                    Robot.shooter.stop();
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
                Robot.intake.roll();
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

            pt.addData("X: ", fp.getX());
            pt.addData("Y: ", fp.getY());
            pt.addData("heading: ", fp.getHeading());
            pt.addData("heading degrees: ", Math.toDegrees(fp.getHeading()));
            pt.addData("Target X: ", targetGoal.getX());
            pt.addData("Target Y: ", targetGoal.getY());
            pt.addData("LL Sees Target: ", res != null && res.isValid());
            pt.update();
            telemetry.update();
            Robot.follower.update();

        }
    }
}
