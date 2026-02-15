package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.concurrent.TimeUnit;

public class LauncherSubsystem {

    // Constants
    public static final double TARGET_DISTANCE = 1.5; // Meters, from center of field to target
    private static final double LAUNCHER_RADIUS = 0.072; // Meters
    private static final double BALL_RADIUS = 0.05; // Meters
    private static final double LAUNCH_ANGLE_DEGREES = 30;
    private static final double TARGET_HEIGHT = 0.8; // Meters
    private static final double MAX_INTAKE_SPEED = 36000; // Degrees per second

    // Hardware - references passed from OpMode
//    private final DcMotorEx launch1;
//    private final DcMotorEx launch2;
//    private final DcMotorEx intake2;
    private final DcMotorEx frontLeft;
    private final DcMotorEx frontRight;
    private final DcMotorEx backLeft;
    private final DcMotorEx backRight;
    private final Limelight3A limelight;

    // State variables
    private double launchDistance = 0; // Meters
    private double launchAngle = 0; // Degrees
    private double requiredSpeed = 0;
    private double flywheelSpeed = 0;

    /**
     * Constructor for LauncherSubsystem - uses existing motors from OpMode
     * @param frontLeft Drive motor reference
     * @param frontRight Drive motor reference
     * @param backLeft Drive motor reference
     * @param backRight Drive motor reference
     * @param launch1 First launcher flywheel motor
     * @param launch2 Second launcher flywheel motor
     * @param intake2 Intake/poker motor
     * @param hardwareMap HardwareMap for Limelight initialization
     */
    public LauncherSubsystem(DcMotorEx frontLeft, DcMotorEx frontRight,
                             DcMotorEx backLeft, DcMotorEx backRight,
                             DcMotorEx launch1, DcMotorEx launch2,
                             DcMotorEx intake2, HardwareMap hardwareMap) {
        // Store motor references
        this.frontLeft = frontLeft;
        this.frontRight = frontRight;
        this.backLeft = backLeft;
        this.backRight = backRight;
//        this.launch1 = launch1;
//        this.launch2 = launch2;
//        this.intake2 = intake2;

        // Initialize limelight
        this.limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(0);
        limelight.start();

        // Set launcher motor modes
//        launch1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        launch2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        intake2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    /**
     * Alternative constructor - initializes launcher motors from HardwareMap
     * Use this if launcher motors aren't needed in main TeleOp
     */
    public LauncherSubsystem(DcMotorEx frontLeft, DcMotorEx frontRight,
                             DcMotorEx backLeft, DcMotorEx backRight,
                             HardwareMap hardwareMap) {
        // Store drive motor references
        this.frontLeft = frontLeft;
        this.frontRight = frontRight;
        this.backLeft = backLeft;
        this.backRight = backRight;

        // Initialize launcher motors from HardwareMap
//        this.launch1 = hardwareMap.get(DcMotorEx.class, "launch1");
//        this.launch2 = hardwareMap.get(DcMotorEx.class, "launch2");
//        this.intake2 = hardwareMap.get(DcMotorEx.class, "intake2");

        // Initialize limelight
        this.limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(0);
        limelight.start();

        // Set launcher motor modes
//        launch1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        launch2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        intake2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    /**
     * Finds the robot's pose using the Limelight
     * @return The robot's Pose3D or null if invalid
     */
    public Pose3D findPose() {
        LLResult result = limelight.getLatestResult();
        if (result.isValid()) {
            return result.getBotpose();
        }
        return null;
    }

    /**
     * Calculates launch statistics based on current robot position
     */
    public void calculateLaunchStats() {
        Pose3D robotPose = findPose();
        if (robotPose == null) {
            return;
        }

        double x = 0;
        double y = 0;

        if (robotPose.getPosition().x >= 0) {
            x = TARGET_DISTANCE - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).x);
            y = TARGET_DISTANCE - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).y);
        } else {
            x = -(TARGET_DISTANCE - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).x));
            y = -(TARGET_DISTANCE - Math.abs(robotPose.getPosition().toUnit(DistanceUnit.METER).y));
        }

        launchDistance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        launchAngle = Math.toDegrees(Math.atan2(y, x));

        requiredSpeed = calculateLaunchVelocity(launchDistance, TARGET_HEIGHT, LAUNCH_ANGLE_DEGREES);
        flywheelSpeed = calculateRequiredSpeed(LAUNCHER_RADIUS, BALL_RADIUS, requiredSpeed);
    }

    /**
     * Rotates the robot to align with the target
     * @param margin The acceptable margin of error in degrees
     */
    public void rotateToTarget(double margin) {
        Pose3D robotPose;
        Pose3D lastKnownPose = null;
        ElapsedTime timer = new ElapsedTime();

        while (timer.time(TimeUnit.SECONDS) < 5) {
            robotPose = findPose();
            if (robotPose != null) {
                lastKnownPose = robotPose;
            }

            if (lastKnownPose == null) {
                // If we don't have a pose, rotate slowly to find target
                setDrivePower(-0.5, 0.5, -0.5, 0.5);
            } else {
                double currentYaw = lastKnownPose.getOrientation().getYaw(AngleUnit.DEGREES);

                if (currentYaw < launchAngle - margin) {
                    setDrivePower(-0.5, 0.5, -0.5, 0.5);
                } else if (currentYaw > launchAngle + margin) {
                    setDrivePower(0.5, -0.5, 0.5, -0.5);
                } else {
                    setDrivePower(0, 0, 0, 0);
                    break;
                }
            }
        }
    }

    /**
     * Calculates required launch velocity based on projectile motion
     * @param x Horizontal distance to target
     * @param y Vertical height of target
     * @param thetaDegrees Launch angle in degrees
     * @return Required launch velocity in m/s
     */
    private double calculateLaunchVelocity(double x, double y, double thetaDegrees) {
        double theta = Math.toRadians(thetaDegrees);
        double launchVelocity = Math.sqrt(
                Math.pow(x, 2) * -9.8 /
                        (2 * Math.pow(Math.cos(theta), 2) * (x * Math.tan(theta) - y))
        );
        return launchVelocity;
    }

    /**
     * Calculates required motor speed in radians per second
     * @param launcherRadius Radius of launcher wheel
     * @param ballRadius Radius of ball
     * @param velocity Required linear velocity
     * @return Angular velocity in radians per second
     */
    private double calculateRequiredSpeed(double launcherRadius, double ballRadius, double velocity) {
        double r = launcherRadius + ballRadius;
        double omega = velocity / r;
        return omega;
    }

    /**
     * Launches the projectile
     */
//    public void launch() {
//        launch1.setVelocity(flywheelSpeed, AngleUnit.RADIANS);
//        launch2.setVelocity(flywheelSpeed, AngleUnit.RADIANS);
//        intake2.setVelocity(MAX_INTAKE_SPEED, AngleUnit.DEGREES);
//
//        // TODO: Add timing logic for when to stop motors
//        // ElapsedTime could be used here based on your specific requirements
//    }

    /**
     * Stops the launcher motors
     */
//    public void stopLauncher() {
//        launch1.setVelocity(0);
//        launch2.setVelocity(0);
//        intake2.setVelocity(0);
//    }
//
//    /**
//     * Complete launch sequence: calculate stats, rotate, and launch
//     */
//    public void rotateAndLaunch() {
//        calculateLaunchStats();
//        rotateToTarget(10);
//        launch();
//    }

    /**
     * Sets power to all drive motors
     * Note: This temporarily takes control of drive motors from TeleOp
     */
    private void setDrivePower(double fl, double fr, double bl, double br) {
        frontLeft.setPower(fl);
        frontRight.setPower(fr);
        backLeft.setPower(bl);
        backRight.setPower(br);
    }

    /**
     * Stops all drive motors - call this to return control to TeleOp
     */
    public void stopDriveMotors() {
        setDrivePower(0, 0, 0, 0);
    }

    // Getters for telemetry and debugging
    public double getLaunchDistance() {
        return launchDistance;
    }

    public double getLaunchAngle() {
        return launchAngle;
    }

    public double getRequiredSpeed() {
        return requiredSpeed;
    }

    public double getFlywheelSpeed() {
        return flywheelSpeed;
    }

    public Limelight3A getLimelight() {
        return limelight;
    }
}