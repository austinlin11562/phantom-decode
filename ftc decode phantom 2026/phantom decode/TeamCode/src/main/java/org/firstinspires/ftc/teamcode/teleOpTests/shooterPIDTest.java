package org.firstinspires.ftc.teamcode.teleOpTests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.arcrobotics.ftclib.controller.PIDController;
//import com.bylazar.configurables.annotations.Configurable;
//import com.bylazar.graph.GraphEntry;
//import com.bylazar.graph.GraphManager;
//import com.bylazar.graph.PanelsGraph;
//import com.bylazar.panels.Panels;
//import com.bylazar.telemetry.TelemetryManager;
//import com.bylazar.utils.LoopTimer;
import com.arcrobotics.ftclib.controller.PIDFController;
import com.bylazar.graph.GraphEntry;
import com.bylazar.graph.GraphManager;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.Range;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.bylazar.telemetry.PanelsTelemetry;
//import com.bylazar.telemetry.TelemetryManager;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.teleop.Tele;

import dev.nextftc.control.ControlSystem;
import dev.nextftc.control.KineticState;
@Config
@TeleOp(name="shooter pid")
public class shooterPIDTest extends LinearOpMode {
    public static double kP = 0;
    public static double kI = 0;
    public static double kD = 0;
    public static double kF = 0;
    public static double targetVel = 1950;
    private PIDFController pid;
    private FtcDashboard dash;

    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx shoot1 = hardwareMap.get(DcMotorEx.class,"shoot1");
        DcMotorEx shoot2 = hardwareMap.get(DcMotorEx.class,"shoot2");
        shoot1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shoot2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        shoot1.setDirection(DcMotor.Direction.FORWARD);
        shoot2.setDirection(DcMotor.Direction.REVERSE);

        shoot1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shoot2.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shoot1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shoot2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        dash = FtcDashboard.getInstance();
        pid = new PIDFController(kP,kI,kD,kF);
        pid.setIntegrationBounds(-10000000, 10000000);
        // Store previous values to detect changes
        double lastKp = kP;
        double lastKi = kI;
        double lastKd = kD;
        double lastKf = kF;
        double lastTarget = targetVel;

        waitForStart();

        while(opModeIsActive()){

            if (kP != lastKp || kI != lastKi || kD != lastKd || kF != lastKf) {
                pid.setPIDF(kP,kI,kD,kF);
                lastKp = kP;
                lastKi = kI;
                lastKd = kD;
                lastKf = kF;
            }

            if (targetVel != lastTarget){
                pid.reset();
                lastTarget = targetVel;
            }

            double currentVel = shoot1.getVelocity();
            double error = targetVel - currentVel;
            double pwrR = pid.calculate(0,error);
            double pwr = Range.clip(pwrR, 0,1);

            shoot1.setPower(pwr);
            shoot2.setPower(pwr);

            // Single telemetry packet for graphing
            TelemetryPacket packet = new TelemetryPacket();
            packet.put("Setpoint", targetVel);
            packet.put("Velocity", currentVel);
            packet.put("Power", pwr);
            packet.put("Error", targetVel - currentVel);
            packet.put("P", pid.getP());
            packet.put("I", pid.getI());
            packet.put("D", pid.getD());
            packet.put("F", pid.getF());
            dash.sendTelemetryPacket(packet);

            telemetry.addData("SP", targetVel);
            telemetry.addData("Vel", currentVel);
            telemetry.addData("Power", pwr);
            telemetry.addData("Error", targetVel - currentVel);
            telemetry.update();
        }
    }
}
