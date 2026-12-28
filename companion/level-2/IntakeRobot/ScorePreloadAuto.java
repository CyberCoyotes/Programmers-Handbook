package frc.robot.opmodes;

import frc.robot.Robot;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.system.Timer;

@Autonomous(name = "Score Preload")
public class ScorePreloadAuto extends PeriodicOpMode {

    private static final double EJECT_SECONDS = 1.0;

    private final Robot robot;
    private final Timer timer = new Timer();

    public ScorePreloadAuto(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void start() {
        timer.restart();
    }

    @Override
    public void periodic() {
        if (timer.hasElapsed(EJECT_SECONDS)) {
            robot.intake.stop();
        } else {
            robot.intake.eject();
        }
    }

    @Override
    public void end() {
        robot.intake.stop();
    }
}
