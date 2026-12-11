package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FlowerIntake {
    private final CRServo flowerIntakeLeft, flowerIntakeRight;

    public FlowerIntake(HardwareMap hardwareMap){
        flowerIntakeLeft = hardwareMap.get(CRServo.class, "flowerIntakeLeft");
        flowerIntakeLeft.setDirection(CRServo.Direction.FORWARD);

        flowerIntakeRight = hardwareMap.get(CRServo.class, "flowerIntakeRight");
        flowerIntakeRight.setDirection(CRServo.Direction.REVERSE);
    }

    public void run(){
        flowerIntakeLeft.setPower(1);
        flowerIntakeRight.setPower(1);
    }

    public void stop(){
        flowerIntakeLeft.setPower(0);
        flowerIntakeRight.setPower(0);
    }

    public double getLeftPower(){
        return flowerIntakeLeft.getPower();
    }

    public double getRightPower(){
        return flowerIntakeRight.getPower();
    }
}