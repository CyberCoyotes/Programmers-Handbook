# **Challenge 6: First Motor**

**Goal:** Hold a button and a motor runs. Let go and it stops.  
**Time:** 90 minutes, with a coach and the Baby Taz practice robot  
**Use:** [Level 4, Commands](guide-to-java-level-4.md#commands-the-new-concept) and [Button Bindings](guide-to-java-level-4.md#button-bindings-triggers)  
**New words:** [subsystem](glossary.md#s), [command](glossary.md#c), [binding](glossary.md#b), [CAN ID](glossary.md#c), [requirement](glossary.md#r)

!!! warning "Before anything moves"
    - The robot is up on blocks, with its wheels off the ground.
    - Hair, sleeves, strings, and fingers are away from the motor. Everyone wears safety glasses.
    - One person holds the driver station with a hand on the disable key.
    - The person who enables the robot says "Enabling!" and waits for "Clear!"

!!! note "Coach: get this ready first"
    <!-- category: hardware-specific gotcha -->

    - **Build the Baby Taz project** on the laptop you will use, before students arrive.
    - **Wire one extra motor** with a Talon FX (a Kraken or Falcon) to the roboRIO's CAN bus. Clamp it down, with nothing attached that can hit a hard stop.
    - **Set its CAN ID to 20** in Phoenix Tuner X. Baby Taz's swerve motors use IDs 0 through 7. If the number in the code matches one of those, a wheel turns instead.
    - Baby Taz is a roboRIO robot, so this code is for 2026. See [What Changes in Your Code](software-setup.md#what-changes-in-your-code) for 2027.

## **Warm-up**

Without notes:

1. What is the difference between a class and an object?
2. Why do we make fields `private`?
3. What does a constructor do?

## **1. Read and Predict**

A **subsystem** is a class that owns one part of the robot, the way `Hopper` owned its count. A **command** is something the robot does. Here is one subsystem with one command:

```java
package frc.robot.subsystems;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class RollerSubsystem extends SubsystemBase {

    private static final int MOTOR_ID = 20;          // match Tuner X
    private static final double ROLLER_SPEED = 0.2;  // 20% power

    private final TalonFX motor = new TalonFX(MOTOR_ID);
    private final DutyCycleOut output = new DutyCycleOut(0);

    public void runRoller() {
        motor.setControl(output.withOutput(ROLLER_SPEED));
    }

    public void stopRoller() {
        motor.setControl(output.withOutput(0));
    }

    public Command runRollerCommand() {
        return Commands.startEnd(
            () -> runRoller(),    // when the command starts
            () -> stopRoller(),   // when the command ends
            this                  // the subsystem this command needs
        );
    }
}
```

The new symbol `() ->` means "here is code to run later." `startEnd` saves the first piece for when the command starts and the second for when it ends.

**Predict,** and write your answers down:

1. Which line makes the motor object?
2. What will the motor do when you press the button? Hold it? Let go?
3. What would you change to run the motor at half power?

## **2. Word Hunt**

Open [`IntakeSubsystem.java`, line 372](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/intake/IntakeSubsystem.java#L372-L379) and [`RobotContainer.java`, line 202](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/RobotContainer.java#L202).

- What does the intake do when the command starts? When it ends?
- Which button runs it, and on whose controller?
- Our 2026 code uses `this::runRoller`. It means the same thing as `() -> runRoller()`.

## **3. Fix It on Paper**

Bugs here can move a real motor, so find these by reading. What would each one do?

**A**

```java
joystick.rightBumper().onTrue(roller.runRollerCommand());
```

**B**

```java
return Commands.startEnd(
    () -> runRoller(),
    () -> runRoller(),
    this
);
```

**C**

```java
joystick.rightBumper().whileTrue(roller.runRoller());
```

## **4. Build It**

1. Open the Baby Taz project in the 2026 version of WPILib VS Code and [make a branch](github-workflow.md).
2. In `src/main/java/frc/robot/subsystems`, make a new file named `RollerSubsystem.java`. Type in the code from step 1.
3. Open `RobotContainer.java`. Add the import with the others at the top:

    ```java
    import frc.robot.subsystems.RollerSubsystem;
    ```

4. Make the object, next to the drivetrain:

    ```java
    private final RollerSubsystem roller = new RollerSubsystem();
    ```

5. Bind the button, inside `configureBindings()`:

    ```java
    joystick.rightBumper().whileTrue(roller.runRollerCommand());
    ```

6. Press **Ctrl+Shift+P** and run **WPILib: Build Robot Code**. Fix any errors.
7. Go through the safety list with your coach. Then deploy, enable, and hold the right bumper.

## **Done When**

- [ ] The motor runs while you hold the right bumper and stops when you let go.
- [ ] The motor stops when the robot is disabled.
- [ ] You changed `ROLLER_SPEED` to `0.1`, deployed again, and saw the difference.
- [ ] You can point to the subsystem, the command, and the binding.
- [ ] Your code is committed on your branch.
- [ ] Your word log has five new words.

## **Stretch: Stop on a Sensor**

For this one you need a CTRE CANrange distance sensor on the same CAN bus, with its own ID. Add these to `RollerSubsystem`:

```java
import com.ctre.phoenix6.hardware.CANrange;
```

```java
private static final int SENSOR_ID = 21;  // match Tuner X

private final CANrange pieceSensor = new CANrange(SENSOR_ID);

public boolean hasPiece() {
    return pieceSensor.getIsDetected().getValue();
}

public Command intakeUntilPieceCommand() {
    return runRollerCommand().until(() -> hasPiece());
}
```

Change the binding to use `intakeUntilPieceCommand()`. Predict what happens when you hold the button and put your notebook in front of the sensor. Then take the notebook away and keep holding. Does the motor start again?

??? note "Coach: answers"
    <!-- category: real-robot demo opportunity -->
    **Fix it on paper:** **A** starts the motor on a press, and letting go does not stop it, because `onTrue` does not end the command on release. **B** never stops the motor when the command ends. **C** does not compile, because `runRoller()` returns `void` and `whileTrue` needs a `Command`.

    **Motor does not move?** Check in this order: the robot is enabled, the controller is on port 0, the ID matches Tuner X, and Tuner X can see the motor.

    **No robot today?** Add a `System.out.println` to `runRoller()` and `stopRoller()`, then run **WPILib: Simulate Robot Code** with a controller plugged in. The messages show when the command starts and ends.

    **Stretch:** the motor stays off after the notebook is gone. The command has finished, and `whileTrue` starts it again only on a new press.

    **Finished code:** [`RollerSubsystem.java` and the sensor version](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/challenges/challenge-6)

**Next:** Finish the [Level 1 capstone](guide-to-java-level-1.md#capstone-matchscorer), then continue to [Level 4](guide-to-java-level-4.md), or to [Level 2](guide-to-java-level-2.md) if you are on an FTC team.
