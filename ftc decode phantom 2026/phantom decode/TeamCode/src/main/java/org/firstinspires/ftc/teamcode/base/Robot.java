package org.firstinspires.ftc.teamcode.base;

import org.firstinspires.ftc.teamcode.drivetrain.mecanum;
import org.firstinspires.ftc.teamcode.localization.pinpoint;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Gate;
import org.firstinspires.ftc.teamcode.drivetrain.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.LauncherSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.carousel;
import org.firstinspires.ftc.teamcode.subsystems.poker;
import org.firstinspires.ftc.teamcode.subsystems.pokerMotor;
import org.firstinspires.ftc.teamcode.subsystems.shooter;
import org.firstinspires.ftc.teamcode.teleOpTests.testIntake;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.time.Duration;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.delays.Delay;
import dev.nextftc.core.commands.utility.LambdaCommand;

//base
public class Robot {

    public static HardwareMap hardwareMap;
    public static mecanum mecanumDrive;
    public static pinpoint pinpoint;
//    public static carousel carousel;
//    public static poker poker;
    public static shooter shooter;
    public static testIntake intake;
    public static Gate gate;
    public static Drivetrain drive;
    public static pokerMotor pokerMotor;

    public static Follower follower;

    public static Pose defaultPose;

    public static boolean a;

    public static void init(HardwareMap hwMap, LinearOpMode opMode, boolean teleOp, int red){
        hardwareMap = hwMap;
//        mecanumDrive = new mecanum(hardwareMap);
        pinpoint = new pinpoint(hardwareMap);
//        carousel = new carousel(hardwareMap);
//        pokerMotor = new pokerMotor(hardwareMap);
//        poker = new poker(hardwareMap);
        shooter = new shooter(hardwareMap);
        intake = new testIntake(hardwareMap);
        gate = new Gate(hardwareMap);
        follower = Constants.createFollower(hwMap);
//        drive = new Drivetrain(hardwareMap);
//        if (red == 1){
//            a = true;
//            defaultPose = new Pose(56,8,Math.toRadians(90));
//        }else{
//            a = false;
//            defaultPose = new Pose(56,8,Math.toRadians(90)).mirror();
//        }

    }

    public void saveEndPose(){
        defaultPose = follower.getPose();
    }

    public static double getVoltage(){
        return hardwareMap.voltageSensor.iterator().next().getVoltage();
    }

    public static Command shoot(){
        return new LambdaCommand()
                .setStart(() -> {
                    Robot.shooter.spin(0.7);
                    new Delay(1.5);
                    Robot.gate.open();
                    Robot.intake.roll();
                    new Delay(1.5);
                    Robot.gate.close();
                    Robot.shooter.stop();
                });
    }

}