package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
@TeleOp (name = "PIDFCE")
public class PIDF_Coefficients extends LinearOpMode {
    public static double D = 0;
    public static double I = 0;
    public static double P = 1.26;
    public static double F = 11.8;
    public static double TARGET_VELOCITY1 = 1500;
    public static double TARGET_VELOCITY2 = 1000;
    @Override
    public void runOpMode() {
        DcMotorEx Outtake = hardwareMap.get(DcMotorEx.class, "Outtake");
        Outtake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Outtake.setVelocityPIDFCoefficients(D,I,P,F);
        waitForStart();
        while (opModeIsActive ()) {
            double activeTarget = gamepad1.y ? TARGET_VELOCITY1 : TARGET_VELOCITY2;
            Outtake.setVelocity(activeTarget);
            double curvelocity = Outtake.getVelocity();
            double error = activeTarget - curvelocity;
            telemetry.addData("Target Velocity", activeTarget);
            telemetry.addData("Curvelocity", curvelocity);
            telemetry.addData("Error", error);
            telemetry.update();
        }
    }
}
