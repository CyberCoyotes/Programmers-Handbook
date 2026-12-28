package frc.robot.subsystems;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.CANrange;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

// Challenge 6 stretch answer: the roller stops itself when the sensor sees a piece.
public class RollerWithSensorSubsystem extends SubsystemBase {

    private static final int MOTOR_ID = 20;          // match Tuner X
    private static final int SENSOR_ID = 21;         // match Tuner X
    private static final double ROLLER_SPEED = 0.2;  // 20% power

    private final TalonFX motor = new TalonFX(MOTOR_ID);
    private final CANrange pieceSensor = new CANrange(SENSOR_ID);
    private final DutyCycleOut output = new DutyCycleOut(0);

    public void runRoller() {
        motor.setControl(output.withOutput(ROLLER_SPEED));
    }

    public void stopRoller() {
        motor.setControl(output.withOutput(0));
    }

    public boolean hasPiece() {
        return pieceSensor.getIsDetected().getValue();
    }

    public Command runRollerCommand() {
        return Commands.startEnd(
            () -> runRoller(),    // when the command starts
            () -> stopRoller(),   // when the command ends
            this                  // the subsystem this command needs
        );
    }

    public Command intakeUntilPieceCommand() {
        return runRollerCommand().until(() -> hasPiece());
    }
}
