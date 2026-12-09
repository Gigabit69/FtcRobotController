package org.firstinspires.ftc.teamcode.Components;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    public DcMotorEx nectarMotor;
    public DcMotorEx pollenMotor;
    public DcMotorEx transferMotor; //technically a continuous servo motor

    public Shooter(HardwareMap imthemap) {

        nectarMotor = imthemap.get(DcMotorEx.class, "bigShooter");
        pollenMotor = imthemap.get(DcMotorEx.class, "littleShooter");
        transferMotor = imthemap.get(DcMotorEx.class, "transferMotor");

    }

    public void shooterInputs(Gamepad shootPad) {

        if (shootPad.a) {
            transferMotor.setPower(1);
            pollenMotor.setVelocity(1000);
        }

        if (shootPad.x) {
            transferMotor.setPower(1);
            nectarMotor.setVelocity(1000);
        }
    }

}
