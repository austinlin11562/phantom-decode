package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.concurrent.TimeUnit;

@TeleOp
public class Launcher extends LinearOpMode {

    public static final double TargetDistance = 1.5; //Meters, from center of field to target. Maybe split into X and Y components if it isn't the same

    public static double launchDistance = 0; //Meters
    public static double launchAngle = 0; //Degrees

    public static double requiredSpeed = 0;
    public static double flywheelSpeed = 0;

    /// rotates the launcher to view the april tag, gets the distance to the april tag, and calculates required speed.
    /// initialDirection 1 -> power positive, 0 -> power negative
    public static Pose3D findPose (Limelight3A ll) {
        LLResult result = ll.getLatestResult();
        if (result.isValid()) {
            return result.getBotpose();
        }
        else return null;
    }
    public static void findLaunchStats(Limelight3A ll) {
        Pose3D robotPose = findPose(ll);
        double x = 0;
        double y = 0;
        if (robotPose == null) {
            return;
        }
        else if (robotPose.getPosition().x >= 0) {
            x = (TargetDistance) - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).x);
            y = (TargetDistance) - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).y);
        }
        else {
            x = -((TargetDistance) - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).x));
            y = -((TargetDistance) - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).y));
        }
        launchDistance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        launchAngle = Math.atan(y / x);

        requiredSpeed = calculateLaunchVelocity(launchDistance, 0.8, 30);
        flywheelSpeed = calculateRequiredSpeed(0.072, 0.05, requiredSpeed);
    }

    public static void rotateLauncherPivot(DcMotor frontLeft, DcMotor frontRight, DcMotor backLeft, DcMotor backRight, double margin, Limelight3A ll) {
        Pose3D robotPose;
        Pose3D lastKnownPose = null;
        ElapsedTime timer = new ElapsedTime();
        while (timer.time(TimeUnit.SECONDS) < 5) {
            robotPose = findPose(ll);
            if (robotPose != null) lastKnownPose = robotPose;
            if (robotPose == null || lastKnownPose.getOrientation().getYaw(AngleUnit.DEGREES) < launchAngle - margin) {
                frontLeft.setPower(0.5);
                backLeft.setPower(0.5);
                frontRight.setPower(0.5);
                backRight.setPower(0.5);
            }
            else if (lastKnownPose.getOrientation().getYaw(AngleUnit.DEGREES) > launchAngle + margin) {
                frontLeft.setPower(-0.5);
                backLeft.setPower(-0.5);
                frontRight.setPower(-0.5);
                backRight.setPower(-0.5);
            }
            else {
                frontLeft.setPower(0);
                backLeft.setPower(0);
                frontRight.setPower(0);
                backRight.setPower(0);
                break;
            }
        }
    }
    /// These two calculate the required speed of the launcher depending on the distance. Only use "calculateLaunchVelocity" as the alpha value of topspin is annoying to get
    public static double calculateLaunchVelocity(double x, double y, double theta)
    {
        theta = Math.toRadians(theta);
        // calculates required launch velocity
        double launchVelocity = Math.sqrt(Math.pow(x, 2)*-9.8/(2*Math.pow(Math.cos(theta), 2)*(x*Math.tan(theta) - y)));
        return(launchVelocity);
    }
    public static double calculateRequiredSpeed(double launcherRadius, double ballRadius, double velocity) {

        double r = launcherRadius + ballRadius;
        double omega = velocity/r;
        // OMEGA IS IN RADIANS PER SECOND
        // Omega is the rotation speed of the motor
        return (omega);
    }
/// starts rotation of launcher flywheel and moves poker "launches" times
    public static void launch(DcMotorEx launch1, DcMotorEx launch2, DcMotorEx intake2, int launches) {
        launch1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launch2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launch1.setVelocity(flywheelSpeed, AngleUnit.RADIANS);
        launch2.setVelocity(flywheelSpeed, AngleUnit.RADIANS);
        intake2.setVelocity(36000, AngleUnit.DEGREES); ///this is the max speed of the motor I believe

        ElapsedTime elapsedTime = new ElapsedTime();
        launch1.setVelocity(0);
        launch2.setVelocity(0);
        intake2.setVelocity(0);
    }

    public static void rotateAndLaunch(DcMotorEx launch1, DcMotorEx launch2, DcMotorEx intake2, DcMotor frontLeft, DcMotor frontRight, DcMotor backLeft, DcMotor backRight, Limelight3A ll) {
        launch1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launch2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launch1.setVelocity(flywheelSpeed, AngleUnit.RADIANS);
        launch2.setVelocity(flywheelSpeed, AngleUnit.RADIANS);

        intake2.setVelocity(36000, AngleUnit.DEGREES); ///this is the max speed of the motor I believe

        findLaunchStats(ll);
        rotateLauncherPivot(frontLeft, frontRight, backLeft, backRight, 10, ll);

        launch1.setVelocity(0);
        launch2.setVelocity(0);
        //intake2.setVelocity(0);
    }


    @Override
    public void runOpMode() throws InterruptedException {
    }
}
