package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.hardware.discrete.DigitalInput;

public class IntakeSubsystem {

    private static final int MOTOR_ID = 20;          // match Tuner X
    private static final int BEAM_BREAK_PORT = 0;
    private static final double INTAKE_THROTTLE = 0.5;
    private static final double EJECT_THROTTLE = -0.5;

    private final CANBus canBus = new CANBus(CANPort.CAN_S2);
    private final TalonFX motor = new TalonFX(MOTOR_ID, canBus);
    private final DigitalInput beamBreak = new DigitalInput(BEAM_BREAK_PORT);

    // --- What the intake can do ---
    public void intake() {
        if (hasPiece()) {
            stop();  // already full, so protect the piece and the motor
        } else {
            motor.setThrottle(INTAKE_THROTTLE);
        }
    }

    public void eject() {
        motor.setThrottle(EJECT_THROTTLE);
    }

    public void stop() {
        motor.setThrottle(0);
    }

    // --- What the intake knows ---
    public boolean hasPiece() {
        return !beamBreak.get();  // the sensor reads false when the beam is blocked
    }

    public boolean noPiece() {
        return !hasPiece();
    }
}
