package org.firstinspires.ftc.teamcode.paths;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;

import org.firstinspires.ftc.teamcode.base.Robot;

public class Path1 {
    private final Follower f;

    public Pose start = new Pose(56.000, 8.000,Math.toRadians(90));
    public Pose shootControl = new Pose(87.677, 20.194);
    public Pose shoot = new Pose(76.903, 78.323,Math.toRadians(45));
    public Pose block = new Pose(110.419,39.871, Math.toRadians(45));

    private int index;

    public Path1(Robot r){
        this.f = r.follower;

        if (!r.a){
            start = start.mirror();
            shootControl = shootControl.mirror();
            shoot = shoot.mirror();
            block = block.mirror();
        }

        index = 0;
    }

    public PathChain scorePath(){
        return f.pathBuilder()
                .addPath(new BezierCurve(
                        start,shootControl,shoot
                )).setLinearHeadingInterpolation(Math.toRadians(90),Math.toRadians(45)).build();
    }

    public PathChain blockPath(){
        return f.pathBuilder()
                .addPath(new BezierLine(
                        shoot,block
                )).setLinearHeadingInterpolation(Math.toRadians(45),Math.toRadians(45)).build();
    }



}
