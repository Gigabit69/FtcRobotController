package org.firstinspires.ftc.teamcode.Components;

import android.annotation.SuppressLint;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Drivetrain {

    public DcMotorEx topRightMotor;
    public DcMotorEx topLeftMotor;
    public DcMotorEx bottomRightMotor;
    public DcMotorEx bottomLeftMotor;
    public float topRightPower;
    public float topLeftPower;
    public float bottomRearPower;

    double xt;
    double yt;

    double x;
    double y;
    double rx;

    public Gamepad gamepad;

    public Drivetrain(HardwareMap hwMap, Gamepad gmPad)
    {
        // This is where stuff is actually happening.

        topRightMotor = hwMap.get(DcMotorEx.class, "topRightMotor");

        topLeftMotor = hwMap.get(DcMotorEx.class, "topLeftMotor");

        bottomRightMotor = hwMap.get(DcMotorEx.class, "bottomRightMotor");

        bottomLeftMotor = hwMap.get(DcMotorEx.class, "bottomLeftMotor");

        gamepad = gmPad;
        

    }



    public void loop()
    {
        float stick_rightx = gamepad.right_stick_x;
        float stick_leftx = gamepad.left_stick_x;
        float stick_righty = gamepad.right_stick_y;
        float stick_lefty = gamepad.left_stick_y;

        topLeftMotor.setPower(stick_lefty + stick_leftx + stick_rightx);
        topRightMotor.setPower(stick_lefty - stick_leftx - stick_rightx);
        bottomLeftMotor.setPower(stick_lefty - stick_leftx + stick_rightx);
        bottomRightMotor.setPower(stick_lefty + stick_leftx - stick_rightx);
    }


    }
