package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class Intake {
    private final DcMotorEx intake;
    private boolean intakeRunning = false;

    public Intake(HardwareMap hardwareMap){
        intake = hardwareMap.get(DcMotorEx.class, "intake");
    }

    public void toggle(){
        intakeRunning = !intakeRunning;
        if(intakeRunning){
            intake.setPower(1);
        } else {
            intake.setPower(0);
        }
    }

    public void stop(){
        intakeRunning = false;
        intake.setPower(0);
    }

    public boolean isRunning() {
        return intakeRunning;
    }
}