package org.firstinspires.ftc.teamcode.OpModes.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.*;

@TeleOp
public class MainTeleOp extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        Drivetrain drivetrain = new Drivetrain(hardwareMap);
        FlowerIntake flowerIntake = new FlowerIntake(hardwareMap);
        Intake intake = new Intake(hardwareMap);
        Launcher launcher = new Launcher(hardwareMap);
        Transfer transfer = new Transfer(hardwareMap);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while(opModeIsActive()){
            drivetrain.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

            if(gamepad1.triangleWasPressed()){
                intake.toggle();
            }

            if(gamepad1.crossWasPressed()){
                launcher.toggle();
            }

            if(gamepad1.dpad_up){
                flowerIntake.run();
            } else if (gamepad1.dpad_down){
                flowerIntake.stop();
            }

            if(gamepad1.right_trigger >= 0.5){
                transfer.feed();
            } else if(gamepad1.left_trigger >= 0.5){
                transfer.reverse();
            } else {
                transfer.stop();
            }

            telemetry.addData("Launcher TPS: ", "%.0f / %.0f", launcher.isRunning(), launcher.ticksPerSecond);
            telemetry.addData("Launcher At Speed: ", launcher.atSpeed());
            telemetry.addData("Intake Running: ", intake.isRunning());
            telemetry.update();
        }
    }
}