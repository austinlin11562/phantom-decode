package org.firstinspires.ftc.teamcode.drivetrain;

import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.control.PIDFController;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierPoint;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.CommandManager;
import dev.nextftc.ftc.GamepadEx;
import dev.nextftc.hardware.impl.MotorEx;

public class Drivetrain {

    private DcMotorEx frontLeft, frontRight, backLeft, backRight;

    private Follower follower;
    private boolean hold;

    public Drivetrain(HardwareMap hardwareMap){
        follower = Constants.createFollower(hardwareMap);
    }

    public void startDrive(){
        follower.startTeleopDrive();
    }

    public void drive(Gamepad g){
        if (!hold){
            follower.setTeleOpDrive(g.left_stick_y,g.left_stick_x,g.right_stick_x,true);
        }
    }

    public void holdPos(Pose pose){

        follower.holdPoint(pose);
        hold = true;
    }

    public void releasePos(){
        hold = false;
    }

    public void periodic(){
        follower.update();
    }










}
