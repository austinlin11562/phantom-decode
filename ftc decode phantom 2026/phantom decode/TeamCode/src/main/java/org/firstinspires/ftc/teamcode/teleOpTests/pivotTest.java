package org.firstinspires.ftc.teamcode.teleOpTests;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import org.firstinspires.ftc.teamcode.subsystems.Launcher;


@TeleOp(name="pivot test")
public class pivotTest extends LinearOpMode {

    public Pose3D robotPose;


    DcMotor frontLeft;
    DcMotor frontRight;
    DcMotor backLeft;
    DcMotor backRight;
    DcMotorEx launcher1;
    DcMotorEx launcher2;
    DcMotorEx intake1;
    DcMotorEx intake2;
    Servo intake3;
    Limelight3A limelight;
    Gamepad currentGamepad1 = new Gamepad();
    Gamepad previousGamepad1 = new Gamepad();

    @Override
    public void runOpMode() throws InterruptedException {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        launcher1 = hardwareMap.get(DcMotorEx.class, "launcher1");
        launcher2 = hardwareMap.get(DcMotorEx.class, "launcher2");

        intake1 = hardwareMap.get(DcMotorEx.class, "intake1");
        intake2 = hardwareMap.get(DcMotorEx.class, "intake2");

        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        intake1.setDirection(DcMotorSimple.Direction.REVERSE);
        intake2.setDirection(DcMotorSimple.Direction.REVERSE);
        //launcher2.setDirection(DcMotorSimple.Direction.REVERSE);

        launcher1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launcher2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        limelight.pipelineSwitch(0);


        limelight.start();

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        while(opModeIsActive()){
            telemetry.addData("Status", "Running");
            previousGamepad1.copy(currentGamepad1);
            currentGamepad1.copy(gamepad1);

            robotPose = Launcher.findPose(limelight);
            LLStatus status = limelight.getStatus();
            telemetry.addData("Name", "%s",
                    status.getName());
            telemetry.addData("LL", "Temp: %.1fC, CPU: %.1f%%, FPS: %d",
                    status.getTemp(), status.getCpu(),(int)status.getFps());
            telemetry.addData("Pipeline", "Index: %d, Type: %s",
                    status.getPipelineIndex(), status.getPipelineType());
            telemetry.addData("Required Angle", Launcher.launchAngle);



            if (robotPose != null) {
                telemetry.addData("Actual Angle", robotPose.getOrientation());
            }
            else {
                telemetry.addData("RobotPose", "null");
            }



            if(currentGamepad1.a) {
                intake1.setVelocity(36000, AngleUnit.DEGREES);
            }
            else {
                intake1.setVelocity(0);
            }
            if(currentGamepad1.b) {
                intake2.setVelocity(36000, AngleUnit.DEGREES);
            }
            else {
                intake2.setVelocity(0);
            }
            if(currentGamepad1.right_trigger > 0.5 && previousGamepad1.right_trigger <= 0.5) {
                //Launcher.launch(launcher1, launcher2, poker, 30);
                Launcher.rotateAndLaunch(launcher1, launcher2, intake1, frontLeft, frontRight, backLeft, backRight, limelight);
            }
            if(currentGamepad1.left_trigger > 0.5) {
                launcher1.setVelocity(360000, AngleUnit.DEGREES);
                launcher2.setVelocity(360000, AngleUnit.DEGREES);
            }
            else {
                launcher1.setVelocity(0);
                launcher2.setVelocity(0);
            }
            telemetry.addData("Limelight: ", limelight);
            //telemetry.addData("LL Data: ", limelight.getLatestResult().getFiducialResults().size());
            //telemetry.addData("Iterations: ", iterations);
            telemetry.update();


        }
    }
}
