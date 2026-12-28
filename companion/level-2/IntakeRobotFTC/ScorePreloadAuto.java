package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Score Preload")
public class ScorePreloadAuto extends LinearOpMode {

    private static final double EJECT_SECONDS = 1.0;

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);
        ElapsedTime timer = new ElapsedTime();

        waitForStart();
        timer.reset();

        while (opModeIsActive()) {
            if (timer.seconds() >= EJECT_SECONDS) {
                robot.intake.stop();
            } else {
                robot.intake.eject();
            }
        }
    }
}
