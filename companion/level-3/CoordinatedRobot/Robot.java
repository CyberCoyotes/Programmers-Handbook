package frc.robot;

import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.ArmSubsystem.ArmPosition;
import frc.robot.subsystems.IntakeSubsystem;
import org.wpilib.driverstation.XboxController;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.telemetry.Telemetry;

public class Robot extends OpModeRobot {

    public final IntakeSubsystem intake = new IntakeSubsystem();
    public final ArmSubsystem arm = new ArmSubsystem();
    public final XboxController driver = new XboxController(0);

    // Runs every loop, after the OpMode's periodic()
    @Override
    public void robotPeriodic() {
        coordinateSubsystems();

        intake.update();
        arm.update();

        Telemetry.log("Intake/State", intake.getState().name());
        Telemetry.log("Intake/Has Piece", intake.hasPiece());
        Telemetry.log("Arm/Target", arm.getTarget().name());
        Telemetry.log("Arm/Motor Rotations", arm.getMotorRotations());
    }

    // The intake must not start by itself the next time the robot is enabled
    @Override
    public void disabledStart() {
        intake.requestIdle();
    }

    // Rule: score only when the arm is really there
    public void requestScore() {
        if (arm.isAt(ArmPosition.SCORE)) {
            intake.requestScore();
        }
    }

    // Rule: the arm follows the intake
    private void coordinateSubsystems() {
        switch (intake.getState()) {
            case IDLE:
                arm.goTo(ArmPosition.STOWED);
                break;
            case INTAKING:
                arm.goTo(ArmPosition.INTAKE);
                break;
            case HOLDING:
            case SCORING:
                arm.goTo(ArmPosition.SCORE);
                break;
        }
    }
}
