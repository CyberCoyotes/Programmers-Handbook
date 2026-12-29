package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Driver TeleOp")
public class DriverTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                robot.intake.requestIntake();
            }
            if (gamepad1.b) {
                robot.requestScore();
            }
            if (gamepad1.x) {
                robot.intake.requestIdle();
            }

            robot.update();

            telemetry.addData("Intake State", robot.intake.getState());
            telemetry.addData("Has Piece", robot.intake.hasPiece());
            telemetry.addData("Arm Target", robot.arm.getTarget());
            telemetry.addData("Arm Ticks", robot.arm.getTicks());
            telemetry.update();
        }
    }
}
