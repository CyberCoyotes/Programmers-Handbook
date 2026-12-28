package frc.robot;

import frc.robot.subsystems.IntakeSubsystem;
import org.wpilib.driverstation.XboxController;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.telemetry.Telemetry;

public class Robot extends OpModeRobot {

    public final IntakeSubsystem intake = new IntakeSubsystem();
    public final XboxController driver = new XboxController(0);

    // Runs every loop, whether the robot is enabled or disabled
    @Override
    public void robotPeriodic() {
        Telemetry.log("Intake/Has Piece", intake.hasPiece());
    }
}
