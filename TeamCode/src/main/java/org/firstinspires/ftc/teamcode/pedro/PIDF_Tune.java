package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp
public class PIDF_Tune extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotorEx Outtake = hardwareMap.get(DcMotorEx.class, "Outtake");
        Outtake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        double Velocity = 0;
        waitForStart();
        while (opModeIsActive()) {
            Outtake.setPower(1);
            double curvelocity = Outtake.getVelocity();
            if (curvelocity > Velocity) {
                Velocity = curvelocity;
            }
            telemetry.addData("Current Velocity", curvelocity);
            telemetry.addData("Max Velocity", Velocity);
            telemetry.update();
        }
    }

}

