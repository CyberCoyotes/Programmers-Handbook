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
            robot.intake.intake();
        } else if (robot.driver.getBButton()) {
            robot.intake.eject();
        } else {
            robot.intake.stop();
        }
    }

    @Override
    public void end() {
        robot.intake.stop();
    }
}
