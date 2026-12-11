package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Drivetrain {
    private final DcMotor FLW, FRW, BLW, BRW;

    public Drivetrain(HardwareMap hardwareMap) {
        FLW = hardwareMap.get(DcMotor.class, "FLW");
        FRW = hardwareMap.get(DcMotor.class, "FRW");
        BLW = hardwareMap.get(DcMotor.class, "BLW");
        BRW = hardwareMap.get(DcMotor.class, "BRW");

        FLW.setDirection(DcMotorSimple.Direction.FORWARD);
        FRW.setDirection(DcMotorSimple.Direction.REVERSE);
        BLW.setDirection(DcMotorSimple.Direction.FORWARD);
        BRW.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void drive(double forward, double strafe, double turn){
        double d = Math.max((Math.abs(forward) + Math.abs(strafe) + Math.abs(turn)), 1);

        FLW.setPower((forward + strafe + turn) / d);
        FRW.setPower((forward - strafe - turn) / d);
        BLW.setPower((forward - strafe + turn) / d);
        BRW.setPower((forward + strafe - turn) / d);
    }

    public void stop(){
        drive(0, 0, 0);
    }
}