package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.ArmSubsystem.ArmPosition;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;

public class Robot {

    public final IntakeSubsystem intake;
    public final ArmSubsystem arm;

    public Robot(HardwareMap hardwareMap) {
        intake = new IntakeSubsystem(hardwareMap);
        arm = new ArmSubsystem(hardwareMap);
    }

    // Every OpMode calls this at the end of its loop
    public void update() {
        coordinateSubsystems();

        intake.update();
        arm.update();
    }

    // Rule: score only when the arm is really there
    public void requestScore() {
        if (arm.isAt(ArmPosition.SCORE)) {
            intake.requestScore();
        }
    }

    // Rule: the arm follows the intake
    private void coordinateSubsystems() {
        switch (intake.getState()) {
            case IDLE:
                arm.goTo(ArmPosition.STOWED);
                break;
            case INTAKING:
                arm.goTo(ArmPosition.INTAKE);
                break;
            case HOLDING:
            case SCORING:
                arm.goTo(ArmPosition.SCORE);
                break;
        }
    }
}
