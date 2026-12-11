package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {
    private final CRServo transfer;

    public Transfer(HardwareMap hardwareMap){
        transfer = hardwareMap.get(CRServo.class, "transfer");
    }

    public void feed(){
        transfer.setPower(1);
    }

    public void reverse(){
        transfer.setPower(-1);
    }

    public void stop(){
        transfer.setPower(0);
    }
}