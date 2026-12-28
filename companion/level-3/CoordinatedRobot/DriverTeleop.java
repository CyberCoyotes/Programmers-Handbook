package frc.robot.opmodes;

import frc.robot.Robot;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop(name = "Driver Teleop")
public class DriverTeleop extends PeriodicOpMode {

    private final Robot robot;

    public DriverTeleop(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void periodic() {
        if (robot.driver.getAButton()) {
            robot.intake.requestIntake();
        }
        if (robot.driver.getBButton()) {
            robot.requestScore();
        }
        if (robot.driver.getXButton()) {
            robot.intake.requestIdle();
        }
    }
}
