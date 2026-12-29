package frc.robot.opmodes;

import frc.robot.Robot;
import frc.robot.subsystems.IntakeSubsystem.IntakeState;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.system.Timer;

@Autonomous(name = "Score Preload")
public class ScorePreloadAuto extends PeriodicOpMode {

    public enum AutoStep {
        SECURE_PIECE,
        SCORE_PIECE,
        DONE
    }

    private static final double TIMEOUT_SECONDS = 5.0;

    private final Robot robot;
    private final Timer timer = new Timer();
    private AutoStep currentStep = AutoStep.SECURE_PIECE;

    public ScorePreloadAuto(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void start() {
        timer.restart();
    }

    @Override
    public void periodic() {
        switch (currentStep) {
            case SECURE_PIECE:
                robot.intake.requestIntake();
                if (robot.intake.getState() == IntakeState.HOLDING) {
                    currentStep = AutoStep.SCORE_PIECE;
                }
                break;

            case SCORE_PIECE:
                robot.requestScore();  // ignored until the arm arrives
                if (robot.intake.getState() == IntakeState.IDLE) {
                    currentStep = AutoStep.DONE;
                }
                break;

            case DONE:
                break;
        }

        // Fallback: if a sensor fails, stop instead of waiting forever
        if (timer.hasElapsed(TIMEOUT_SECONDS)) {
            robot.intake.requestIdle();
            currentStep = AutoStep.DONE;
        }
    }
}
