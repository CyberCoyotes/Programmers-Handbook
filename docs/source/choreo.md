# **Guide to Autonomous: Choreo Path Planning**

## **Who Is This For?**

Students who design autonomous paths. You can start designing paths before you can write the code that runs them.

**Prerequisites:** [Autonomous Basics](autonomous-basics.md)
**Install:** [Software Setup](software-setup.md)

!!! warning "2027 status, checked December 28, 2026"
    ChoreoLib, the code that follows Choreo paths, does not have a version for the WPILib 2027 beta yet. Watch the [Choreo releases](https://github.com/SleipnirGroup/Choreo/releases). The path design skills in this guide carry over. The code examples are for 2026.

## **What is Choreo?**

**Choreo** (say it like the start of "choreography") is a path planner for FRC robots. You mark where the robot should go, and Choreo calculates the fastest way to drive there within what your motors, weight, and wheels can do.

| | PathPlanner | Choreo |
| :---- | :---- | :---- |
| **How it builds a path** | Curves that you shape | Math that finds the fastest route |
| **Robot limits** | You set speed limits by hand | Worked out from your robot's measurements |
| **What it needs from you** | More tuning | Accurate robot measurements |

A Choreo path can look odd because it follows what the robot can really do. A path that looks less smooth can still be faster.

## **Your First Path**

### **Step 1: Open the Project**

Open Choreo, then open the `.chor` file in the robot project's `src/main/deploy/choreo/` folder. To start a new project, save it in that same folder.

### **Step 2: Add a Path**

1. Click **+** in the path list.
2. Give it a descriptive name, such as `StartToFirstPiece`.
3. Click the field to place the starting position, then the ending position.

### **Step 3: Generate and Preview**

Press **G** to generate the path, then **Space** to play it. Look at the path, the total time, and the speed graphs.

### **Step 4: Run It on the Robot**

Commit the `.chor` file and the new `.traj` file, then tell your mentor the path's name. Connecting it can be as short as one line:

```java
autoFactory.trajectoryCmd("StartToFirstPiece")
```

Now adjust the waypoints, generate again, and make it better.

## **Who Does What**

| Students focus on | Mentors handle at first |
| :---- | :---- |
| Designing paths and placing waypoints | Installing ChoreoLib |
| Adding constraints and event markers | Setting up the `AutoFactory` |
| Pairing paths with commands | Tuning how the drivetrain follows a path |
| Testing and improving | The auto chooser and odometry reset |

Path design shows results right away, and strategy matters more than setup code. The setup is nearly the same every year, and you can learn it once the ideas make sense.

## **Path Design**

### **Waypoint Types**

| Type | Key | What it sets | Use it for |
| :---- | :---- | :---- | :---- |
| **Pose** | `1` | Position and heading | Start, end, and scoring positions |
| **Translation** | `2` | Position only | Points in the middle, where Choreo can pick the heading |
| **Empty** | `3` | Nothing by itself | Holding a constraint. It can't be the last point. |

### **Keyboard Shortcuts**

| Key | Action |
| :---- | :---- |
| `1`, `2`, `3` | Choose the waypoint type to add |
| `Shift` + `1`, `2`, `3` | Change the selected waypoint's type |
| `Delete` | Delete the selected waypoint |
| `Q` / `E` | Rotate the selected waypoint |
| `W` `A` `S` `D` | Nudge the selected waypoint |
| `G` | Generate the path |
| `Space` | Play or stop the animation |
| `Ctrl` + `Z` | Undo |

The [full list](https://choreo.autos/usage/controls-shortcuts/) is in the Choreo docs.

### **Do and Don't**

**Do:**

- Start and end with **Pose** waypoints, because heading matters there
- Use **Translation** waypoints in the middle
- Generate often, and watch the animation each time
- Test on the real robot

**Don't:**

- Put waypoints too close together, which makes strange paths
- Add constraints you don't need, because Choreo needs room to find a fast route

## **Constraints**

A constraint tells Choreo what the robot must do, or must not do, along the way.

| Constraint | Use it to |
| :---- | :---- |
| **Stop Point** | Come to a full stop at a waypoint |
| **Max Velocity** | Slow down near game pieces |
| **Max Acceleration** | Make a section gentler |
| **Max Angular Velocity** | Limit spinning so the camera can see tags |
| **Point At** | Keep facing one spot on the field |
| **Keep In** (circle, rectangle, lane) | Stay inside an area |
| **Keep Out** (circle) | Stay away from an obstacle |

To add one, choose it from the toolbar, then click a waypoint. For a section of the path, click the first and last waypoints of that section.

```text
Waypoint 1 (Pose): starting position
Waypoint 2 (Translation): curve around the obstacle
Waypoint 3 (Pose): scoring position
  ├── Stop Point
  └── Max Velocity: 1 m/s
```

## **Event Markers**

An event marker starts a robot action partway through a path. Place one from the toolbar, choose its waypoint, and set a time offset. A negative offset happens before the waypoint, and a positive one happens after.

```text
Path: StartToFirstPiece
├── Waypoint 1: start
│     └── Marker "Intake" at +0.0 s
└── Waypoint 2: game piece
      └── Marker "Shoot" at +0.5 s
```

In code, connect each marker to a command. The name must match exactly:

```java
trajectory.atTime("Intake").onTrue(IntakeCommands.intake(intake));
trajectory.atTime("Shoot").onTrue(ShooterCommands.shoot(shooter));
```

If you move a marker to a different waypoint, generate the path again or the change won't take effect.

## **Building a Competition Auto**

### **Think in Segments**

Break a long auto into short paths:

```text
Auto: "Left - 3 Piece"
├── StartToFirstPiece
├── FirstPieceToScore
├── ScoreToSecondPiece
└── SecondPieceToScore
```

Short paths are easier to test, can be reused in other autos, and let the code make decisions between them, such as "if we missed the piece, skip the shot." You can also mark a waypoint as a **Split** to cut one path into numbered pieces that the code runs separately.

### **Name Paths So Anyone Can Read Them**

Use `[Start]To[End]` or `[Start]_[End]`, and stick to letters, numbers, and underscores.

| Good | Bad |
| :---- | :---- |
| `StartToFirstPiece` | `path1` |
| `RtTrench_Middle` | `test` |
| `ScoreToMidline` | `asdf` |

### **Draw Once for Both Alliances**

Design every path for the **blue** alliance. With alliance flipping turned on in the `AutoFactory`, ChoreoLib mirrors the path when we are red. Test both colors, because this setting is easy to miss.

## **Testing**

**In Choreo:**

1. Generate the path and watch the animation.
2. Check that the time is reasonable.
3. Look for spikes in the speed graphs.

**On the robot:**

1. Test one path at a time.
2. With the robot **disabled**, check that the dashboard shows it in the right place.
3. Run it slowly first by lowering Max Velocity.
4. Compare where the robot stopped with where it should have stopped.
5. Adjust, generate, and test again.

| Problem | Likely cause | Try this |
| :---- | :---- | :---- |
| Robot drifts off the path | Odometry is off | Check wheel diameter and gear ratio |
| Path takes too long | Too many constraints | Remove the ones you don't need |
| Robot runs past the end | It never had to stop | Add a Stop Point |
| Path looks jerky | Waypoints too close | Spread them out |
| Path won't generate | Constraints conflict | Remove them one at a time to find the conflict |

!!! note "Coach"
    <!-- category: common student misconception -->
    **A path that ends in the wrong place is usually not a path problem.** Drive the robot a measured distance by hand and compare it with odometry before anyone moves a waypoint. Otherwise students "fix" the path to hide a wheel measurement error, and every other path is still wrong.

## **Robot Measurements**

Choreo can only plan well if it knows the robot. These are the values from our 2026 robot's Choreo project. **Measure again every season**, and again if the robot gains or loses a mechanism.

| Setting | What it means | 2026 Rebuilt |
| :---- | :---- | :---- |
| Mass | Robot weight, ready to play | 115 lb (52.2 kg) |
| MOI | How hard the robot is to spin | 6.1 kg·m² |
| Module position | Swerve module distance from robot center | 13.5 in forward, 13.5 in sideways |
| Bumpers | Robot center to bumper edge | 17.5 in on every side |
| Wheel radius | Center of the wheel to the carpet | 2 in |
| Gearing | Drive motor turns per wheel turn | 5.27 |
| Motor max speed | Top motor speed used for planning | 6380 RPM |
| Motor max torque | Motor torque used for planning | 1.2 N·m |
| COF | Wheel grip on carpet | 1.0 |

If paths are too slow, too aggressive, or impossible, check these first.

## **The Code Side**

Read this when you are ready to learn the setup. The examples use ChoreoLib 2026, installed from `https://choreo.autos/lib/ChoreoLib2026.json`.

### **AutoFactory Setup**

```java
autoFactory = new AutoFactory(
    drivetrain::getPose,           // Where is the robot?
    drivetrain::resetOdometry,     // How do we set its position?
    drivetrain::followTrajectory,  // How do we follow a path?
    true,                          // Flip paths for the red alliance
    drivetrain                     // The subsystem it needs
);
```

See `createAutoFactory()` in our 2026 [`CommandSwerveDrivetrain.java`](https://github.com/CyberCoyotes/2026-Rebuilt/blob/main/src/main/java/frc/robot/subsystems/CommandSwerveDrivetrain.java) for the version that ran on a robot.

### **A Simple Two-Piece Auto**

```java
public Command twoPieceAuto() {
    return Commands.sequence(
        // Reset odometry once, at the start of the first path
        autoFactory.resetOdometry("StartToFirstPiece"),

        // Run the intake while driving. The step ends when the path ends.
        Commands.deadline(
            autoFactory.trajectoryCmd("StartToFirstPiece"),
            IntakeCommands.intake(intake)
        ),

        autoFactory.trajectoryCmd("FirstPieceToScore"),
        ShooterCommands.shoot(shooter).withTimeout(2.0)
    );
}
```

### **Routines with Event Markers**

This is the pattern our 2026 autos used. A routine holds the path and its markers together:

```java
public AutoRoutine firstPieceRoutine() {
    final AutoRoutine routine = autoFactory.newRoutine("FirstPiece");
    final AutoTrajectory toPiece = routine.trajectory("StartToFirstPiece");

    // When autonomous starts: set the position, then drive
    routine.active().onTrue(
        Commands.sequence(
            toPiece.resetOdometry(),
            toPiece.cmd()
        )
    );

    // Along the way: react to the markers
    toPiece.atTime("Intake").onTrue(IntakeCommands.intake(intake));

    return routine;
}
```

### **Choosing on the Dashboard**

```java
private final AutoChooser autoChooser = new AutoChooser();

public RobotContainer() {
    autoChooser.addRoutine("First Piece", this::firstPieceRoutine);
    autoChooser.addCmd("Two Piece", this::twoPieceAuto);
    SmartDashboard.putData("AutoChooser", autoChooser);
}

public Command getAutonomousCommand() {
    return autoChooser.selectedCommand();
}
```

## **Path Checklist**

- [ ] The name is descriptive
- [ ] The start matches where the robot will be placed
- [ ] The end is where the next step needs the robot
- [ ] Stop points and speed limits make sense
- [ ] Marker names match the code
- [ ] The animation looks right
- [ ] The `.chor` and `.traj` files are committed
- [ ] It was tested on the robot, as both red and blue

## **More Help**

- [Choreo documentation](https://choreo.autos/)
- [ChoreoLib: getting started](https://choreo.autos/choreolib/getting-started/)
- [Level 5](guide-to-java-level-5.md) explains odometry and how path following corrects itself
