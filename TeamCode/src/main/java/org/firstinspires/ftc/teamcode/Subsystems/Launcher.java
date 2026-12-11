package org.firstinspires.ftc.teamcode.Subsystems;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Launcher {
    private static final double COUNTS_PER_MOTOR_REV = 28;
    private static final double TARGET_RPM = 1200;
    private static final double TPS_TOLERANCE = 50;
    public static final double ticksPerSecond = (TARGET_RPM / 60) * COUNTS_PER_MOTOR_REV;

    private final DcMotorEx launcher;
    private boolean launcherRunning = false;

    public Launcher(HardwareMap hardwareMap){
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        launcher.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
    }

    public void toggle(){
        launcherRunning = !launcherRunning;

        if(launcherRunning){
            launcher.setVelocity(ticksPerSecond);
        } else {
            launcher.setVelocity(0);
        }
    }

    public void stop(){
        launcherRunning = false;
        launcher.setVelocity(0);
    }

    public boolean atSpeed(){
        return launcherRunning && Math.abs(launcher.getVelocity() - ticksPerSecond) < TPS_TOLERANCE;
    }

    public boolean isRunning(){
        return launcherRunning;
    }
}