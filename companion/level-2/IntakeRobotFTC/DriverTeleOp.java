package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Driver TeleOp")
public class DriverTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Runs once, when you press INIT
        Robot robot = new Robot(hardwareMap);

        waitForStart();

        // Runs over and over, from START until STOP
        while (opModeIsActive()) {
            if (gamepad1.a) {
                robot.intake.intake();
            } else if (gamepad1.b) {
                robot.intake.eject();
            } else {
                robot.intake.stop();
            }

            telemetry.addData("Has Piece", robot.intake.hasPiece());
            telemetry.update();
        }

        robot.intake.stop();
    }
}
