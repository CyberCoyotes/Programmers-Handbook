# Programmer's Handbook — Companion Projects

Every major code example from the handbook lives here as a standalone source file, organized by level. Each project is referenced from the handbook with a direct link.

## Structure

```
companion/
  challenges/challenge-1 to 5/  Pure Java answers for the beginner challenges
  challenges/challenge-6/       FRC WPILib + CTRE (one motor, one button)
  level-1/MatchScorer/          Pure Java (no hardware)
  level-2/IntakeRobot/          WPILib 2027 OpModes + CTRE
  level-2/IntakeRobotFTC/       The same robot in the current FTC SDK
  level-3/CoordinatedRobot/     WPILib 2027 OpModes + CTRE (state machines)
  level-3/CoordinatedRobotFTC/  The same robot in the current FTC SDK
  level-4/CommandIntake/        FRC WPILib command-based
  level-5/ElevatorAuto/         FRC WPILib + CTRE + Choreo
  level-6/VisionAssistedAuto/   FRC WPILib + CTRE + Limelight
```

## Link Convention

Handbook files reference companion projects with:

```markdown
> **Full project:** [`companion/level-N/ExampleName`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/level-N/ExampleName)
```

## Notes

- Source files use the package structure they would have inside a real project (`frc.robot.*`, `org.firstinspires.ftc.teamcode.*`).
- In Levels 2 and 3, put each file in the folder that its `package` line names.
- Files are not part of a full Gradle project — they are standalone reference sources. A full deployable project skeleton is a future addition.
- CI verifies that expected files exist on every push. It also compiles the pure Java challenge answers.
