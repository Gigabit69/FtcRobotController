package org.firstinspires.ftc.teamcode.Components;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    public DcMotorEx intakeMotor;
    public DcMotorEx topSortingWheel;
    public DcMotorEx bottomSortw;

    public HardwareMap hwMap;

    public Intake(HardwareMap hwMap)
    {
        intakeMotor = hwMap.get(DcMotorEx.class, "intakeMotor");
        topSortingWheel = hwMap.get(DcMotorEx.class, "topSortingWheel");
        bottomSortw = hwMap.get(DcMotorEx.class, "bottomSortingWheel");

    }



    public void intakeInputs(Gamepad gmPad) {
        if (gmPad.right_trigger != 0){
            intakeMotor.setPower(0.5);
            topSortingWheel.setPower(0.5);
            bottomSortw.setPower(0.5);
        }

        if (gmPad.left_trigger != 0){
            intakeMotor.setPower(-0.5);
            topSortingWheel.setPower(-0.5);
            bottomSortw.setPower(-0.5);
        }

    }

}
