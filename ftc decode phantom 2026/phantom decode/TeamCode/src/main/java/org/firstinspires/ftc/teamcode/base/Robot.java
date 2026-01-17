package org.firstinspires.ftc.teamcode.base;

import org.firstinspires.ftc.teamcode.drivetrain.mecanum;
import org.firstinspires.ftc.teamcode.localization.pinpoint;
import org.firstinspires.ftc.teamcode.subsystems.carousel;
import org.firstinspires.ftc.teamcode.subsystems.poker;
import org.firstinspires.ftc.teamcode.subsystems.pokerMotor;
import org.firstinspires.ftc.teamcode.subsystems.shooter;
import org.firstinspires.ftc.teamcode.teleOpTests.testIntake;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

//base
public class Robot {

    public static HardwareMap hardwareMap;
    public static mecanum mecanumDrive;
    public static pinpoint pinpoint;
//    public static carousel carousel;
//    public static poker poker;
    public static shooter shooter;
    public static testIntake intake;
    public static pokerMotor pokerMotor;

    public static void init(HardwareMap hwMap, LinearOpMode opMode, boolean teleOp){
        hardwareMap = hwMap;
//        mecanumDrive = new mecanum(hardwareMap);
        pinpoint = new pinpoint(hardwareMap);
//        carousel = new carousel(hardwareMap);
        pokerMotor = new pokerMotor(hardwareMap);
//        poker = new poker(hardwareMap);
        shooter = new shooter(hardwareMap);
        intake = new testIntake(hardwareMap);


    }

    public static double getVoltage(){
        return hardwareMap.voltageSensor.iterator().next().getVoltage();
    }

}