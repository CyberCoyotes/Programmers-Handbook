package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

public class ArmSubsystem {

    // Each position carries its own encoder value. Measure these on your robot.
    public enum ArmPosition {
        STOWED(0),
        INTAKE(300),
        SCORE(800);

        public final int ticks;

        ArmPosition(int ticks) {
            this.ticks = ticks;
        }
    }

    private static final double POWER_PER_TICK = 0.005;
    private static final double MAX_POWER = 0.4;
    private static final int TOLERANCE_TICKS = 25;

    private final DcMotor motor;

    private ArmPosition target = ArmPosition.STOWED;

    public ArmSubsystem(HardwareMap hardwareMap) {
        motor = hardwareMap.get(DcMotor.class, "arm");
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        // This makes the current position zero, so press INIT with the arm stowed
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);  // we do our own control below
    }

    // --- Requests ---
    public void goTo(ArmPosition position) {
        target = position;
    }

    // --- Questions ---
    public ArmPosition getTarget() {
        return target;
    }

    public int getTicks() {
        return motor.getCurrentPosition();
    }

    public boolean isAt(ArmPosition position) {
        int errorTicks = position.ticks - getTicks();
        return Math.abs(errorTicks) < TOLERANCE_TICKS;
    }

    // --- Call once per loop: move toward the target ---
    public void update() {
        int errorTicks = target.ticks - getTicks();
        double power = errorTicks * POWER_PER_TICK;
        motor.setPower(Range.clip(power, -MAX_POWER, MAX_POWER));
    }
}
