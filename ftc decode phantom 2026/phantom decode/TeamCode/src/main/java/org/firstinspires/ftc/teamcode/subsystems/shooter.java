package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.gamepad.ToggleButtonReader;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

public class shooter {

    private DcMotorEx shoot1;
    private DcMotorEx shoot2;

    public ToggleButtonReader shootButton;
    public ToggleButtonReader shootIntakeButton;

    private PIDController pid;

    double kP =0;
    double kI =0;
    double kD =0;

    double currentVel;
    double targetVel;


    public shooter(HardwareMap hardwareMap){
        shoot1 = hardwareMap.get(DcMotorEx.class,"shoot1");
        shoot2 = hardwareMap.get(DcMotorEx.class,"shoot2");
        shoot1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shoot2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shoot1.setDirection(DcMotorSimple.Direction.FORWARD);
        shoot2.setDirection(DcMotorSimple.Direction.REVERSE);
        shoot1.setPower(0);
        shoot2.setPower(0);

        pid = new PIDController(kP,kI,kD);
        pid.setTolerance(50.0);
        pid.setIntegrationBounds(-10000000, 10000000);
        targetVel = 0;
    }

    public void spin(double power){
        shoot1.setPower(power);
        shoot2.setPower(power);
    }

    public void stop(){
        shoot1.setPower(0);
        shoot2.setPower(0);
    }

    public void shootIntake(){
        shoot1.setPower(-0.5);
        shoot2.setPower(-0.5);
    }

    //pid stuff
    double error;
    double power;

    public void setShooter(){
        currentVel = shoot1.getVelocity(); //returns in ticks per sec, convert to radians using your formula or currentVel = shoot1.getVelocity(AngleUnit.RADIANS) * 72;
        error = targetVel - currentVel;
        power = pid.calculate(0, error);
        power = Range.clip(power, -1, 1);
        shoot1.setPower(power);
        shoot2.setPower(power);
    }

    public void setTargetVel(double vel){
        targetVel = vel;
    }

    public double getTargetVel() {
        return targetVel;
    }


    public double getCurrentVelocity() {
        return currentVel;
    }

    public void resetPID(){
        pid.reset();
    }

    public void setPIDCoefficients(double p, double i, double d) {
        kP = p;
        kI = i;
        kD = d;
        pid.setPID(p, i, d);
    }
    public void setP(double p) {
        kP = p;
        pid.setP(p);
    }

    public void setI(double i) {
        kI = i;
        pid.setI(i);
    }

    public void setD(double d) {
        kD = d;
        pid.setD(d);
    }
    public double getP() { return kP; }
    public double getI() { return kI; }
    public double getD() { return kD; }

    public double getError(){
        return pid.getPositionError();
    }

    public double getCurrentPower(){
        return shoot1.getPower();
    }

    public boolean atTargetVelocity(){
        return pid.atSetPoint();
    }



}
