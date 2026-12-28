package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class IntakeSubsystem {

    private static final double INTAKE_POWER = 0.5;
    private static final double EJECT_POWER = -0.5;

    private final DcMotor motor;
    private final DigitalChannel beamBreak;

    public IntakeSubsystem(HardwareMap hardwareMap) {
        // These names must match the robot configuration on the Driver Hub
        motor = hardwareMap.get(DcMotor.class, "intake");
        beamBreak = hardwareMap.get(DigitalChannel.class, "intakeBeam");
        beamBreak.setMode(DigitalChannel.Mode.INPUT);
    }

    // --- What the intake can do ---
    public void intake() {
        if (hasPiece()) {
            stop();  // already full, so protect the piece and the motor
        } else {
            motor.setPower(INTAKE_POWER);
        }
    }

    public void eject() {
        motor.setPower(EJECT_POWER);
    }

    public void stop() {
        motor.setPower(0);
    }

    // --- What the intake knows ---
    public boolean hasPiece() {
        return !beamBreak.getState();  // the sensor reads false when the beam is blocked
    }

    public boolean noPiece() {
        return !hasPiece();
    }
}
