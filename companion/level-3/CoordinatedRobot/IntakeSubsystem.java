package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.hardware.discrete.DigitalInput;

public class IntakeSubsystem {

    public enum IntakeState {
        IDLE,       // motor off
        INTAKING,   // pulling a piece in
        HOLDING,    // piece secured, gentle grip
        SCORING     // pushing the piece out
    }

    private static final int MOTOR_ID = 20;          // match Tuner X
    private static final int BEAM_BREAK_PORT = 0;
    private static final double INTAKE_THROTTLE = 0.5;
    private static final double HOLD_THROTTLE = 0.05;
    private static final double SCORE_THROTTLE = -0.5;

    private final CANBus canBus = new CANBus(CANPort.CAN_S2);
    private final TalonFX motor = new TalonFX(MOTOR_ID, canBus);
    private final DigitalInput beamBreak = new DigitalInput(BEAM_BREAK_PORT);

    private IntakeState currentState = IntakeState.IDLE;

    // --- Requests: ask for a change ---
    public void requestIntake() {
        if (currentState == IntakeState.IDLE) {
            currentState = IntakeState.INTAKING;
        }
    }

    public void requestScore() {
        if (currentState == IntakeState.HOLDING) {
            currentState = IntakeState.SCORING;
        }
    }

    public void requestIdle() {
        currentState = IntakeState.IDLE;
    }

    // --- Questions: ask what is happening ---
    public IntakeState getState() {
        return currentState;
    }

    public boolean hasPiece() {
        return !beamBreak.get();  // the sensor reads false when the beam is blocked
    }

    // --- Call once per loop: run the current state ---
    public void update() {
        switch (currentState) {
            case IDLE:
                motor.setThrottle(0);
                break;

            case INTAKING:
                motor.setThrottle(INTAKE_THROTTLE);
                if (hasPiece()) {
                    currentState = IntakeState.HOLDING;
                }
                break;

            case HOLDING:
                motor.setThrottle(HOLD_THROTTLE);
                if (!hasPiece()) {
                    currentState = IntakeState.IDLE;  // we dropped it
                }
                break;

            case SCORING:
                motor.setThrottle(SCORE_THROTTLE);
                if (!hasPiece()) {
                    currentState = IntakeState.IDLE;
                }
                break;
        }
    }
}
