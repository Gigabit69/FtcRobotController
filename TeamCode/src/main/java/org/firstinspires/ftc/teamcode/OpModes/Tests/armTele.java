package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.Components.Arm;
import org.firstinspires.ftc.teamcode.Components.Lights;

@TeleOp(name = "Arm tele")
public class armTele extends OpMode {

    Arm bras;
    Lights quoteendquoteservo;
    Gamepad limbPad;

    @Override
    public void init() {

        bras = new Arm(hardwareMap);
        quoteendquoteservo = new Lights(hardwareMap);
        limbPad = gamepad1;

    }

    @Override
    public void loop() {

        bras.armInputs(limbPad);

        telemetry.addData("left trigger", limbPad.left_trigger);
        telemetry.addData("right trigger", limbPad.right_trigger);
        telemetry.addData("position", bras.position);

    }
}
