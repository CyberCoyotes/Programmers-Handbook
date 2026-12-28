package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class IntakeSubsystem {

    public enum IntakeState {
        IDLE,       // motor off
        INTAKING,   // pulling a piece in
        HOLDING,    // piece secured, gentle grip
        SCORING     // pushing the piece out
    }

    private static final double INTAKE_POWER = 0.5;
    private static final double HOLD_POWER = 0.05;
    private static final double SCORE_POWER = -0.5;

    private final DcMotor motor;
    private final DigitalChannel beamBreak;

    private IntakeState currentState = IntakeState.IDLE;

    public IntakeSubsystem(HardwareMap hardwareMap) {
        // These names must match the robot configuration on the Driver Hub
        motor = hardwareMap.get(DcMotor.class, "intake");
        beamBreak = hardwareMap.get(DigitalChannel.class, "intakeBeam");
        beamBreak.setMode(DigitalChannel.Mode.INPUT);
    }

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
        return !beamBreak.getState();  // the sensor reads false when the beam is blocked
    }

    // --- Call once per loop: run the current state ---
    public void update() {
        switch (currentState) {
            case IDLE:
                motor.setPower(0);
                break;

            case INTAKING:
                motor.setPower(INTAKE_POWER);
                if (hasPiece()) {
                    currentState = IntakeState.HOLDING;
                }
                break;

            case HOLDING:
                motor.setPower(HOLD_POWER);
                if (!hasPiece()) {
                    currentState = IntakeState.IDLE;  // we dropped it
                }
                break;

            case SCORING:
                motor.setPower(SCORE_POWER);
                if (!hasPiece()) {
                    currentState = IntakeState.IDLE;
                }
                break;
        }
    }
}
