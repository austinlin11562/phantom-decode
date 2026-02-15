package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.base.Robot;
import org.firstinspires.ftc.teamcode.paths.Path1;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.CommandManager;
import dev.nextftc.core.commands.delays.Delay;
import dev.nextftc.core.commands.utility.LambdaCommand;

@Autonomous(name="red auto")
public class redAuto extends LinearOpMode {
    Robot r;
    private Timer pathTimer, actionTimer, opmodeTimer;

    public Pose start = new Pose(88.000, 8.000);
    public Pose shootControl = new Pose(87.677, 20.194);
    public Pose shoot = new Pose(84.12903225806448, 83.99999999999997);
    public Pose block = new Pose(94.12903225806453,15.806451612903238);

    private PathChain scorePath, blockPath;

//    private int pathState;
    @Override
    public void runOpMode() throws InterruptedException {
        Robot.init(hardwareMap, this, true, 1);
        Robot.follower.setStartingPose(new Pose(88.000,8.000, Math.toRadians(90)));
        buildPaths();
        opmodeTimer = new Timer();
        opmodeTimer.resetTimer();

//        setPathState(0);


        Robot.gate.open();

        Command moveScorePath = new LambdaCommand()
                .setStart(() -> Robot.follower.followPath(scorePath))
                .setStop((interrupted) -> Robot.follower.holdPoint(shoot))
                .setIsDone(() -> !Robot.follower.isBusy());

        Command shootMech = Robot.shoot();

        Command moveBlockPath = new LambdaCommand()
                .setStart(() -> Robot.follower.followPath(blockPath))
                .setStop((interrupted) -> Robot.follower.holdPoint(block))
                .setIsDone(() -> !Robot.follower.isBusy());

        Command hold = new LambdaCommand()
                .setStart(() -> Robot.follower.holdPoint(block))
                .setIsDone(() -> false);

        Command autoSequence = moveScorePath
                .then(shootMech).then(moveBlockPath).then(hold);

        CommandManager.INSTANCE.scheduleCommand(autoSequence);

        waitForStart();
        while(opModeIsActive()){
            Robot.follower.update();
            CommandManager.INSTANCE.run();

//            switch(pathState) {
//                case 0:
//                    Robot.follower.followPath(scorePath);
//                    setPathState(1);
//                    break;
//                case 1:
//                    if (!Robot.follower.isBusy()) {
//                        Robot.follower.holdPoint(shoot);
//
//                        setPathState(2);
//                    }
//                    break;
//                case 2:
//                    if (!Robot.follower.isBusy()) {
//                        Robot.follower.followPath(blockPath);
//                        setPathState(3);
//                    }
//                    break;
//                case 3:
//                    if (!Robot.follower.isBusy()) {
//                        Robot.follower.holdPoint(block);
//                        setPathState(-1);
//                    }
//                    break;
//            }
        }
    }

    public void buildPaths(){
        scorePath = Robot.follower.pathBuilder().addPath(new BezierLine(
                start,shoot
        )).setLinearHeadingInterpolation(Math.toRadians(90),Math.toRadians(-45)).build();

        blockPath = Robot.follower.pathBuilder().addPath(new BezierLine(
                shoot,block
        )).setTangentHeadingInterpolation().build();
    }

//    public void setPathState(int state){
//        pathState = state;
//        pathTimer.resetTimer();
//    }
}
