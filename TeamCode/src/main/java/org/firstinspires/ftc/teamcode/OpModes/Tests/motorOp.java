package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.Timer;
import java.util.TimerTask;

@TeleOp(name = "motor op")
public class motorOp extends OpMode {

    Gamepad apePad;
    DcMotorEx motor;
    Timer timer;
    TimerTask task;
    public ElapsedTime runtime = new ElapsedTime();
    public double apeTime;
    int mode = 0;
    String label;

    class shoot extends TimerTask { @Override public void run() { motor.setVelocity(0); } }

    @Override
    public void init() {

        motor = hardwareMap.get(DcMotorEx.class, "motor");
        apePad = gamepad1;
        timer = new Timer();
        task = new shoot();

    }

    @Override
    public void loop() {

        if (apePad.xWasPressed()) {
            mode++;
        }

        if (mode % 2 == 0) {
            if (apePad.aWasPressed()) {
                motor.setVelocity(1200);
                timer.schedule(new shoot(), 4951);
            }
            label = "TimerTask mode";
        }

        else if (mode % 2 == 1) {
            if (apePad.aWasPressed()) {
                motor.setVelocity(1200);
                apeTime = Math.floor(runtime.seconds());
            }
            if (Math.floor(runtime.seconds()) - apeTime == 5) {
                motor.setVelocity(0);
            }
            label = "apeTime mode";
        }

        telemetry.addData("mode?", label);

    }

}
