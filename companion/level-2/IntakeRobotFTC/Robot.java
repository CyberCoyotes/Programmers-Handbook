package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;

public class Robot {

    public final IntakeSubsystem intake;

    public Robot(HardwareMap hardwareMap) {
        intake = new IntakeSubsystem(hardwareMap);
    }
}
