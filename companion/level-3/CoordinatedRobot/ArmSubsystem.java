package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.hardware.bus.CANPort;

public class ArmSubsystem {

    // Each position carries its own encoder value. Measure these on your robot.
    public enum ArmPosition {
        STOWED(0.0),
        INTAKE(10.0),
        SCORE(25.0);

        public final double motorRotations;

        ArmPosition(double motorRotations) {
            this.motorRotations = motorRotations;
        }
    }

    private static final int MOTOR_ID = 21;               // match Tuner X
    private static final double THROTTLE_PER_ROTATION = 0.1;
    private static final double MAX_THROTTLE = 0.3;
    private static final double TOLERANCE_ROTATIONS = 1.0;

    // The encoder reads zero at power-up, so turn the robot on with the arm stowed
    private final CANBus canBus = new CANBus(CANPort.CAN_S2);
    private final TalonFX motor = new TalonFX(MOTOR_ID, canBus);

    private ArmPosition target = ArmPosition.STOWED;

    // --- Requests ---
    public void goTo(ArmPosition position) {
        target = position;
    }

    // --- Questions ---
    public ArmPosition getTarget() {
        return target;
    }

    public double getMotorRotations() {
        return motor.getPosition().getValueAsDouble();
    }

    public boolean isAt(ArmPosition position) {
        double errorRotations = position.motorRotations - getMotorRotations();
        return Math.abs(errorRotations) < TOLERANCE_ROTATIONS;
    }

    // --- Call once per loop: move toward the target ---
    public void update() {
        double errorRotations = target.motorRotations - getMotorRotations();
        double throttle = errorRotations * THROTTLE_PER_ROTATION;
        motor.setThrottle(Math.clamp(throttle, -MAX_THROTTLE, MAX_THROTTLE));
    }
}
