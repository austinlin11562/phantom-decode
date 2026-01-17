package org.firstinspires.ftc.teamcode.localization;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;

public class pinpoint {
    //gobilda pinpoint docs
    private final GoBildaPinpointDriver odo;

    private final double xOffset = -178;
    private final double yOffset = 0;
    private double startPosX;
    private double startPosY;
    private double startHeading = 0; //radians

    public pinpoint(HardwareMap hardwareMap){
        odo = hardwareMap.get(GoBildaPinpointDriver.class,"odo");

        odo.setOffsets(xOffset,yOffset, DistanceUnit.MM);
        odo.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        //switch based on how x and y values change
        odo.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        reset();
//        odo.setPosition(new Pose2D(DistanceUnit.MM,startPosX,startPosY, AngleUnit.RADIANS,startHeading));
    }

    public void reset(){
        odo.resetPosAndIMU();
    }

    public void recalibrateIMU(){
        odo.recalibrateIMU();
    }

    public double getCurrentX(DistanceUnit distanceUnit){
        return odo.getPosX(distanceUnit);
    }
    public double getCurrentY(DistanceUnit distanceUnit){
        return odo.getPosY(distanceUnit);
    }

    public double getCurrentHeading() {
        return odo.getHeading(AngleUnit.RADIANS);
    }

    public Pose2D getCurrentPose(){
        return odo.getPosition();
    }

    public double getLinVelX(){
        return odo.getVelX(DistanceUnit.MM);
    }

    public double getLinVelY(){
        return odo.getVelY(DistanceUnit.MM);
    }

    public double getAngVel(){
        return odo.getHeadingVelocity(UnnormalizedAngleUnit.RADIANS);
    }

    public void update(){
        odo.update();
    }

    public void setX(double x,DistanceUnit distanceUnit){
        odo.setPosX(x,distanceUnit);
    }

    public void setY(double y,DistanceUnit distanceUnit){
        odo.setPosX(y,distanceUnit);
    }

    public void setHeading(double heading){
        odo.setHeading(heading, AngleUnit.RADIANS);
    }


}