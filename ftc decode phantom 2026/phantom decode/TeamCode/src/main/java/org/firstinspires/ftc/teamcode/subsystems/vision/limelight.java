package org.firstinspires.ftc.teamcode.subsystems.vision;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.geometry.Pose;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class limelight {
    private final Limelight3A limelight;

    public limelight(HardwareMap hardwareMap) {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        // Configure pipeline (0-9)
        limelight.pipelineSwitch(0);

        // Start polling for data
        limelight.start();
    }

    /**
     * Check if Limelight sees a valid target
     */
//    public boolean hasTarget() {
//        LLResult result = limelight.getLatestResult();
//        return result != null && result.isValid();
//    }
//
//    /**
//     * Get the robot's pose from MegaTag (fused April tag solution)
//     */
//    public Pose getRobotPose() {
//        LLResult result = limelight.getLatestResult();
//        if (result != null && result.isValid()) {
//            // MegaTag provides botpose in field coordinates
//            Pose3D botpose = result.getBotpose();
//
//            // Convert to Pedro Pathing Pose (X, Y in inches, heading in radians)
//            // Note: You may need to transform coordinates based on your field setup
//            return new Pose(
//                    botpose.getPosition().x,
//                    botpose.getPosition().y,
//                    Math.toRadians(botpose.getOrientation().getYaw(AngleUnit.RADIANS))
//            );
//        }
//        return null;
//    }
//
//    /**
//     * Get horizontal offset to target (tx)
//     */
//    public double getTargetX() {
//        LLResult result = limelight.getLatestResult();
//        if (result != null && result.isValid()) {
//            return result.getTx();
//        }
//        return 0;
//    }
//
//    /**
//     * Get vertical offset to target (ty)
//     */
//    public double getTargetY() {
//        LLResult result = limelight.getLatestResult();
//        if (result != null && result.isValid()) {
//            return result.getTy();
//        }
//        return 0;
//    }
//
//    /**
//     * Get target area (0-100%)
//     */
//    public double getTargetArea() {
//        LLResult result = limelight.getLatestResult();
//        if (result != null && result.isValid()) {
//            return result.getTa();
//        }
//        return 0;
//    }
//
//    /**
//     * Get distance to specific April tag
//     */
////    public double getDistanceToTag(int aprilTagId) {
////        LLResult result = limelight.getLatestResult();
////        if (result != null && result.isValid()) {
////            for (LLResultTypes.FiducialResult fiducial : result.getFiducialResults()) {
////                if (fiducial.getFiducialId() == aprilTagId) {
////                    // Calculate distance from target pose
////                    Pose3D targetPose = fiducial.getTargetPose_RobotSpace();
////                    return Math.hypot(targetPose.getX(), targetPose.getY());
////                }
////            }
////        }
////        return -1;
////    }
//
//    /**
//     * Get angle to specific April tag
//     */
//    public double getAngleToTag(int aprilTagId) {
//        LLResult result = limelight.getLatestResult();
//        if (result != null && result.isValid()) {
//            for (LLResultTypes.FiducialResult fiducial : result.getFiducialResults()) {
//                if (fiducial.getFiducialId() == aprilTagId) {
//                    Pose3D targetPose = fiducial.getTargetPose_RobotSpace();
//                    return Math.atan2(targetPose.getY(), targetPose.getX());
//                }
//            }
//        }
//        return 0;
//    }
//
//    public void stop() {
//        limelight.stop();
//    }
}