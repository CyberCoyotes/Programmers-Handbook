# **Guide to Autonomous: Basics**

## **Who Is This For?**

Students who can write subsystems and commands and want the robot to act on its own.

**Prerequisites:** [Level 4: FRC Basics](guide-to-java-level-4.md)
**Next:** [Choreo Path Planning](choreo.md)

## **What is Autonomous?**

Each FRC match starts with an **autonomous period**, when the robot runs with no driver input. In 2026 it was 20 seconds long. Check the current game manual, because the length can change from season to season.

Your autonomous code should:

- Start from a known position on the field
- Carry out planned actions (drive, score, pick up game pieces)
- End in a good position for teleop

A good routine scores before the driver touches a controller. That is often the difference between winning and losing.

!!! warning "These examples use 2026 WPILib"
    In 2027, `SmartDashboard` and `SendableChooser` are replaced by Tunables and `Selectable`, and the field origin moves to the center of the field. See [What Changes in Your Code](software-setup.md#what-changes-in-your-code).

In the examples, `drivetrain.drive(x, y, rotation)` stands for whatever drive method your drivetrain has. On our CTRE swerve robots, that is `applyRequest(...)`.

## **Start Here: Do Nothing**

Every robot needs a "do nothing" auto as a safe fallback:

```java
public Command doNothingAuto() {
    return Commands.none();
}
```

If your best auto breaks at a competition, you can select this one and at least not crash into anything.

## **Basic Auto: Drive Forward for a Time**

```java
public Command driveForwardAuto() {
    return Commands.sequence(
        // Drive forward at 30% speed for 2 seconds
        Commands.run(() -> drivetrain.drive(0.3, 0, 0), drivetrain)
            .withTimeout(2.0),

        // Stop
        Commands.runOnce(() -> drivetrain.drive(0, 0, 0), drivetrain)
    );
}
```

This works when all you need is to get off the line, but it has problems:

- The distance changes with battery voltage and carpet friction
- The robot does not know whether it went the right distance
- It can't recover if something goes wrong

## **Better: Drive a Distance**

Odometry tells us how far the robot has moved, so we can stop at a distance instead of a time:

```java
public Command driveDistanceAuto(double meters) {
    return Commands.sequence(
        // Call the current position (0, 0)
        Commands.runOnce(() -> drivetrain.resetOdometry(new Pose2d()), drivetrain),

        // Drive until we have traveled the target distance
        Commands.run(() -> drivetrain.drive(0.3, 0, 0), drivetrain)
            .until(() -> drivetrain.getPose().getTranslation().getNorm() >= meters)
            .withTimeout(4.0),  // Give up if we get stuck

        // Stop
        Commands.runOnce(() -> drivetrain.drive(0, 0, 0), drivetrain)
    );
}
```

Resetting to (0, 0) is fine for a first auto. Once you use paths or vision, reset to the robot's real starting position on the field instead.

## **Where Autos Live**

In command-based code, an autonomous routine is a command. The framework asks `RobotContainer` for it when autonomous starts:

```java
public class RobotContainer {

    public Command getAutonomousCommand() {
        return driveForwardAuto();
    }
}
```

## **Choosing an Auto Before the Match**

Most teams have several routines and pick one from the dashboard:

```java
public class RobotContainer {

    private final SendableChooser<Command> autoChooser = new SendableChooser<>();

    public RobotContainer() {
        autoChooser.setDefaultOption("Do Nothing", Commands.none());
        autoChooser.addOption("Drive Forward", driveForwardAuto());
        autoChooser.addOption("Score Preload", scorePreloadAuto());

        SmartDashboard.putData("Auto Chooser", autoChooser);
    }

    public Command getAutonomousCommand() {
        return autoChooser.getSelected();
    }
}
```

## **Combining Driving and Mechanisms**

Real routines drive and score:

```java
private Command scorePreloadAuto() {
    return Commands.sequence(
        // Step 1: Drive to the scoring position
        driveDistanceAuto(1.5),

        // Step 2: Raise the arm and wait for it to arrive
        ArmCommands.goToPosition(arm, ArmPosition.SCORE),
        Commands.waitUntil(() -> arm.isAtTarget()).withTimeout(2.0),

        // Step 3: Score
        IntakeCommands.outtake(intake).withTimeout(0.5),

        // Step 4: Stow the arm
        ArmCommands.goToPosition(arm, ArmPosition.STOW)
    );
}
```

To save time, do two things at once:

```java
private Command fasterScorePreloadAuto() {
    return Commands.sequence(
        // Drive AND raise the arm. This step ends when both finish.
        Commands.parallel(
            driveDistanceAuto(1.5),
            ArmCommands.goToPosition(arm, ArmPosition.SCORE)
        ),
        IntakeCommands.outtake(intake).withTimeout(0.5)
    );
}
```

[Level 5](guide-to-java-level-5.md) covers sequences, parallels, races, and deadlines in detail.

!!! note "Coach"
    <!-- category: let them fail here -->
    **Let students run the time-based auto on a full battery, then on a tired one.** Mark both stopping points with tape. The gap explains why we use odometry better than any slide does.

## **When to Use Path Planning**

| Simple approach | Path planning |
| :---- | :---- |
| Drive straight, turn, drive straight | Smooth curved paths |
| Guess the distances | Use exact field coordinates |
| One action at a time | Several actions along the way |
| Tune each move by hand | Software works out the speeds |

Move to path planning when you need to score more than one or two game pieces, stop within a few inches of a target, or curve around obstacles.

**We use Choreo.** It works out the fastest path your robot can physically drive, so it needs accurate robot measurements. PathPlanner is a good alternative that we used for two seasons. It is more forgiving to set up but can take more tuning. In 2025, either one would have given us the same mediocre results, because what held us back had nothing to do with the path planner.

Continue to [Choreo Path Planning](choreo.md), or see the [PathPlanner documentation](https://pathplanner.dev/).

## **Auto Best Practices**

1. **Always have a fallback.** Make "Do Nothing" the default option.
2. **Name autos clearly.** `"Left - 2 Piece"` and `"Left - 3 Piece (risky)"` make sense to a drive coach under pressure. `"Auto 4"` does not.
3. **Reset odometry once, at the start.** Match it to where the robot really is.
4. **Add timeouts.** One stuck sensor should not use up the whole period:

    ```java
    IntakeCommands.intake(intake)
        .until(() -> intake.hasPiece())
        .withTimeout(3.0)
    ```

5. **Log each step.** You will want to know which step failed after the match:

    ```java
    Commands.runOnce(() -> System.out.println("Auto: driving to score"))
    ```

6. **Test one thing at a time:**
    1. Does the robot drive in the right direction?
    2. Does it go the right distance?
    3. Does it stop in the right place?
    4. Do the mechanisms work?
    5. Does the full auto work?

## **Quick Reference**

```java
// Drive for a time
Commands.run(() -> drivetrain.drive(0.3, 0, 0), drivetrain).withTimeout(2.0)

// Drive until something is true
Commands.run(() -> drivetrain.drive(0.3, 0, 0), drivetrain).until(() -> atTarget())

// Wait for a mechanism
Commands.waitUntil(() -> arm.isAtTarget())

// At the same time, or one after another
Commands.parallel(driveCommand, armCommand)
Commands.sequence(step1, step2, step3)
```

## **What's Next?**

1. **[Learn Choreo](choreo.md)** and design your first path
2. **[Add vision](guide-to-java-level-6.md)** so the robot can correct its position
3. **Build longer routines** with several game pieces and decisions along the way
