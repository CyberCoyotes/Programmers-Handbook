# **Guide to Java \- Level 3: State Machines**

## **Who Is This For?**

FTC and FRC students who can write a subsystem and an OpMode, and whose code is starting to tangle. If you've ever added one more `if` and broken two other things, this guide is for you.  
**Prerequisites:** [Level 2: Robot Code Organization](guide-to-java-level-2.md) (or equivalent experience)  
**Time to Complete:** 2-3 weeks alongside competition prep  
**Reference:** [Glossary](glossary.md)

By the end, you'll have an intake and an arm that work together without the driver managing every step.

---

## **Your Learning Path**

```mermaid
%%{init: {"flowchart": {"rankSpacing": 18, "padding": 8}}}%%
flowchart LR
    L1["<div style='width:76px'>1<br/>Java<br/>basics</div>"]
    L2["<div style='width:76px'>2<br/>Robot<br/>code</div>"]
    L3["<div style='width:76px'>3<br/>State<br/>machines</div>"]
    L4["<div style='width:76px'>4<br/>Command<br/>based</div>"]
    L5["<div style='width:76px'>5<br/>Auto<br/>paths</div>"]
    L6["<div style='width:76px'>6<br/>Field<br/>vision</div>"]

    L1 --> L2 --> L3 --> L4 --> L5 --> L6

    classDef here stroke:#c62828,stroke-width:5px,font-weight:bold
    class L3 here
```

You are at Level 3, outlined in red.

---

## **Which Robot Are You Using?**

State machines are plain Java, so they are the same in FTC and FRC. Only the hardware lines and the main loop differ.

| Your robot | What to do |
| :---- | :---- |
| 2027 FRC robot (Systemcore) | Use the main examples |
| This season's FTC robot (Control Hub) | Read Parts 1-5 for the ideas, then use [Current FTC Season](#current-ftc-season) |
| Baby Taz or another roboRIO robot | Read for the ideas, and use the [name table in Level 2](guide-to-java-level-2.md#same-job-different-names) |

!!! warning "2027 code is still in beta"
    These examples were checked against the WPILib `2027.1-1.1-beta` source on December 28, 2026. Names can still change before the final release.

---

## **Part 1: When Booleans Stop Working**

In Level 2, `hasPiece()` answered one question, and that was enough. Now suppose the intake also needs to hold a piece and score it. You might add a boolean for each:

```java
private boolean isIntaking = false;
private boolean isHolding = false;
private boolean isScoring = false;
```

Now every button has to keep all of them in step:

```java
if (robot.driver.getAButton()) {
    isIntaking = true;
    isHolding = false;   // don't forget this
    isScoring = false;   // or this
}
```

Forget one line, and the intake is holding and scoring at the same time. What should the motor do then? Nobody decided, so the robot will surprise you.

Three booleans can be combined in eight ways. Only four make sense here: the intake is doing one of the three things, or none of them. The other four are bugs waiting to happen.

**Signs that you need something better:**

- Two or more booleans describe what one mechanism is doing
- Setting one boolean means you must remember to clear another
- You can't say what the mechanism is doing without reading several variables

!!! note "Coach"
    <!-- category: common student misconception -->
    **Not everything needs a state machine.** If a button runs a motor while it is held, an `if/else` is clearer. Keep `hasPiece()` as a helper too, because it answers a question about the world, not about what the mechanism is doing. Reach for an enum when a mechanism has three or more modes, or when a sensor changes the mode by itself.

**Try this:** Find a subsystem in your code with two or more booleans. List every combination. Cross out the ones that should never happen.

---

## **Part 2: One Variable, One State**

A **state machine** follows three rules:

1. The mechanism is always in exactly **one state**.
2. Each state has **one clear behavior**.
3. The mechanism moves between states only for **reasons you chose**.

### **Draw It First**

Here is the intake as a drawing. Each box is a state, and each arrow is a reason to leave it:

```mermaid
%%{init: {"flowchart": {"rankSpacing": 60, "padding": 8}}}%%
flowchart LR
    A["<div style='width:90px'>IDLE</div>"]
    B["<div style='width:90px'>INTAKING</div>"]
    C["<div style='width:90px'>HOLDING</div>"]
    D["<div style='width:90px'>SCORING</div>"]

    A -->|A button| B
    B -->|piece seen| C
    C -->|B button| D
    D -->|piece gone| A
```

Two more arrows are left out to keep the drawing simple. Losing the piece takes `HOLDING` back to `IDLE`, and the X button takes any state back to `IDLE`.

!!! note "Coach"
    <!-- category: real-robot demo opportunity -->
    **Draw this on the whiteboard with the team.** Draw the boxes, then ask, "What makes us leave this state?" Students often know what the robot should do better than they can write it in Java. Check that every state has a way out. A state with no exit is a stuck robot.

### **Write It as an Enum**

An **enum** is a type with a short list of allowed values:

```java
public enum IntakeState {
    IDLE,       // motor off
    INTAKING,   // pulling a piece in
    HOLDING,    // piece secured, gentle grip
    SCORING     // pushing the piece out
}

private IntakeState currentState = IntakeState.IDLE;
```

One variable replaces three booleans. The intake can't be holding and scoring at once, because `currentState` has room for only one answer.

Call it `IntakeState`, not `State`. When your robot has an intake, an arm, and a shooter, the full name tells you which one you're reading about.

### **Run It with a Switch**

A `switch` picks the code for the current state. This method runs once per loop:

```java
public void update() {
    switch (currentState) {
        case IDLE:
            motor.setThrottle(0);
            break;

        case INTAKING:
            motor.setThrottle(INTAKE_THROTTLE);
            if (hasPiece()) {
                currentState = IntakeState.HOLDING;
            }
            break;

        // HOLDING and SCORING follow the same pattern
    }
}
```

Each `case` does two jobs: run the motor, then check for a reason to leave. Don't forget `break`. Without it, Java keeps going into the next case.

**Try this:** Write the `HOLDING` and `SCORING` cases yourself. Then compare them with the full class in Part 3.

---

## **Part 3: Requests In, Sensors Decide**

The driver doesn't set the state. The driver **asks**, and the subsystem decides:

```java
public void requestScore() {
    if (currentState == IntakeState.HOLDING) {
        currentState = IntakeState.SCORING;
    }
}
```

If the driver presses score with no piece, nothing happens. The rule lives in one place, so no button and no auto can break it.

The move from `INTAKING` to `HOLDING` is stricter still. There is no `requestHolding()`. The only way in is for the sensor to see a piece. **A state should be true about the robot, not a wish.**

Here is the whole class:

```java
package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.hardware.discrete.DigitalInput;

public class IntakeSubsystem {

    public enum IntakeState {
        IDLE,       // motor off
        INTAKING,   // pulling a piece in
        HOLDING,    // piece secured, gentle grip
        SCORING     // pushing the piece out
    }

    private static final int MOTOR_ID = 20;          // match Tuner X
    private static final int BEAM_BREAK_PORT = 0;
    private static final double INTAKE_THROTTLE = 0.5;
    private static final double HOLD_THROTTLE = 0.05;
    private static final double SCORE_THROTTLE = -0.5;

    private final CANBus canBus = new CANBus(CANPort.CAN_S2);
    private final TalonFX motor = new TalonFX(MOTOR_ID, canBus);
    private final DigitalInput beamBreak = new DigitalInput(BEAM_BREAK_PORT);

    private IntakeState currentState = IntakeState.IDLE;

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
        return !beamBreak.get();  // the sensor reads false when the beam is blocked
    }

    // --- Call once per loop: run the current state ---
    public void update() {
        switch (currentState) {
            case IDLE:
                motor.setThrottle(0);
                break;

            case INTAKING:
                motor.setThrottle(INTAKE_THROTTLE);
                if (hasPiece()) {
                    currentState = IntakeState.HOLDING;
                }
                break;

            case HOLDING:
                motor.setThrottle(HOLD_THROTTLE);
                if (!hasPiece()) {
                    currentState = IntakeState.IDLE;  // we dropped it
                }
                break;

            case SCORING:
                motor.setThrottle(SCORE_THROTTLE);
                if (!hasPiece()) {
                    currentState = IntakeState.IDLE;
                }
                break;
        }
    }
}
```

It has three groups of methods:

| Group | Who calls it | Examples |
| :---- | :---- | :---- |
| **Requests** | OpModes | `requestIntake()`, `requestScore()` |
| **Questions** | Anyone | `getState()`, `hasPiece()` |
| **Update** | `Robot`, once per loop | `update()` |

### **Who Calls `update()`?**

`Robot` does. WPILib runs `robotPeriodic()` every loop, right after the OpMode's `periodic()`:

```java
@Override
public void robotPeriodic() {
    intake.update();
}
```

So each loop has an order: **the OpMode asks, then the robot acts.** Both teleop and auto get it, and neither has to remember to call it.

`robotPeriodic()` also runs while the robot is disabled. Motors can't move then, but the state is still remembered. To keep the intake from starting by itself the next time you enable, clear it:

```java
@Override
public void disabledStart() {
    intake.requestIdle();
}
```

!!! note "Coach"
    <!-- category: common student misconception -->
    **"I pressed the button and nothing happened."** Often the request was ignored on purpose. Ask, "What state was it in?" and look at telemetry together. Students begin to see the difference between a broken button and a rule that is doing its job.

**Try this:** Add an `EJECTING` state that pushes a piece out for the driver even when the sensor is broken. Which request starts it? What makes it end?

---

## **Part 4: Two Subsystems That Work Together**

Now add an arm. It has three positions, and each one carries its own encoder value:

```java
public enum ArmPosition {
    STOWED(0.0),
    INTAKE(10.0),
    SCORE(25.0);

    public final double motorRotations;

    ArmPosition(double motorRotations) {
        this.motorRotations = motorRotations;
    }
}
```

This is an enum with a constructor, like the ones you wrote in Level 1. `ArmPosition.SCORE.motorRotations` is `25.0`.

The arm doesn't need `MOVING` and `ARRIVED` states. It has one target, and one question:

```java
public boolean isAt(ArmPosition position) {
    double errorRotations = position.motorRotations - getMotorRotations();
    return Math.abs(errorRotations) < TOLERANCE_ROTATIONS;
}
```

Use the simplest thing that works. Here, that's a helper method.

!!! warning "This arm control is simplified"
    The arm slows down as it gets close to its target, which is the "P" in PID. A real arm also has to fight gravity, which comes in [Level 5](guide-to-java-level-5.md). The position and throttle numbers are examples. Measure your own, start with a low `MAX_THROTTLE`, and keep everyone clear. The arm can move as soon as you enable the robot.

### **Put the Rules in Robot**

The intake shouldn't know about the arm, and the arm shouldn't know about the intake. `Robot` owns both, so the rules that connect them belong there.

**Rule 1: The arm follows the intake.**

```java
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
```

`HOLDING` has no `break`, on purpose. It shares the code below it with `SCORING`.

**Rule 2: Score only when the arm is there.**

```java
public void requestScore() {
    if (arm.isAt(ArmPosition.SCORE)) {
        intake.requestScore();
    }
}
```

The driver now needs three buttons, and never has to think about the arm. Press A to collect, B to score, and X to cancel.

!!! note "Coach"
    <!-- category: let them fail here -->
    **Let a team practice without Rule 2 first.** Someone will press score while the arm is still rising and drop the piece. Then ask, "What did the robot need to check?" Students who find this rule themselves tend to add the next one without being told.

**Try this:** Write a third rule in plain English for your own robot. Then decide which class it belongs in.

---

## **Part 5: State-Based Autonomous**

In Level 2, your auto used a timer. It ejected for one second whether or not the piece came out. Now your robot knows what is happening, so the auto can wait for the real thing.

An auto is a list of steps, and the robot is always on one of them. That's a state machine too:

```java
package frc.robot.opmodes;

import frc.robot.Robot;
import frc.robot.subsystems.IntakeSubsystem.IntakeState;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.system.Timer;

@Autonomous(name = "Score Preload")
public class ScorePreloadAuto extends PeriodicOpMode {

    public enum AutoStep {
        SECURE_PIECE,
        SCORE_PIECE,
        DONE
    }

    private static final double TIMEOUT_SECONDS = 5.0;

    private final Robot robot;
    private final Timer timer = new Timer();
    private AutoStep currentStep = AutoStep.SECURE_PIECE;

    public ScorePreloadAuto(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void start() {
        timer.restart();
    }

    @Override
    public void periodic() {
        switch (currentStep) {
            case SECURE_PIECE:
                robot.intake.requestIntake();
                if (robot.intake.getState() == IntakeState.HOLDING) {
                    currentStep = AutoStep.SCORE_PIECE;
                }
                break;

            case SCORE_PIECE:
                robot.requestScore();  // ignored until the arm arrives
                if (robot.intake.getState() == IntakeState.IDLE) {
                    currentStep = AutoStep.DONE;
                }
                break;

            case DONE:
                break;
        }

        // Fallback: if a sensor fails, stop instead of waiting forever
        if (timer.hasElapsed(TIMEOUT_SECONDS)) {
            robot.intake.requestIdle();
            currentStep = AutoStep.DONE;
        }
    }
}
```

Follow it through:

1. `SECURE_PIECE` asks to intake. The piece is already loaded, so the sensor sees it right away, and the intake moves to `HOLDING`.
2. `Robot` raises the arm, because the arm follows the intake.
3. `SCORE_PIECE` asks to score every loop. Rule 2 ignores it until the arm arrives.
4. When the piece is gone, the intake returns to `IDLE`, and the auto is done.

The auto never mentions the arm. The rules you wrote for the driver protect the auto as well.

| Timed auto | State-based auto |
| :---- | :---- |
| Moves on when time is up | Moves on when a sensor says so |
| Can't tell if a step failed | Has a fallback when a step takes too long |
| One action at a time | The arm and intake can work together |

### **Every Wait Needs a Way Out**

If the sensor cable falls out, the robot never sees a piece. Without the timeout, this auto would run the intake until autonomous ends. Give every step that waits on a sensor a fallback.

### **What About Driving?**

This auto stays in one place so that you can focus on the steps. Driving along a path needs its own tools. FRC teams use a planner such as [Choreo](choreo.md), covered in [Level 5](guide-to-java-level-5.md). FTC teams choose from other tools, and we don't know yet which planners will support FTC on Systemcore. The step pattern works with any of them: ask the drivetrain to go, then move on when it arrives.

!!! note "Coach"
    <!-- category: real-robot demo opportunity -->
    **Unplug the sensor and run the auto.** Do it with the robot on blocks. Ask what telemetry shows and which step it is stuck on. Then watch the timeout end it. Now students have practiced the debugging they'll need between matches.

**Try this:** Add a step called `BACK_AWAY` between `SCORE_PIECE` and `DONE`. What would tell the robot that the step is finished?

---

## **Part 6: Debugging State Machines**

### **Show the State First**

When something goes wrong, the first question is always "What state is it in?" Put the answer on the dashboard:

```java
Telemetry.log("Intake/State", intake.getState().name());
Telemetry.log("Intake/Has Piece", intake.hasPiece());
Telemetry.log("Arm/Target", arm.getTarget().name());
Telemetry.log("Arm/Motor Rotations", arm.getMotorRotations());
```

### **Print Every Change**

To see how the robot got into a state, send every change through one method:

```java
private void setState(IntakeState newState) {
    if (newState != currentState) {
        System.out.println("Intake: " + currentState + " to " + newState);
        currentState = newState;
    }
}
```

Then use `setState(IntakeState.HOLDING)` wherever you wrote `currentState = IntakeState.HOLDING`.

### **Common Bugs**

| What you see | Likely cause | What to check |
| :---- | :---- | :---- |
| Stuck in one state | The reason to leave never becomes true | Is the sensor plugged in? Does its value change? |
| Flickers between two states | The sensor reading is bouncing | Require the reading to hold for a moment (see [debounce](glossary.md#d)) |
| A button does nothing | The request is being ignored | Is it in the state that request needs? |
| The state changes, but nothing moves | `update()` is not being called | Is it in `robotPeriodic()`? |
| Two states' code runs at once | A `break` is missing | Look at the end of each `case` |

**Try this:** Ask a teammate to hide one bug from this table in your code. Find it using only telemetry.

---

## **Capstone: Intake and Arm Together**

Build the whole robot from this level.

**The task:**

- Press **A**. The arm lowers and the intake runs until it has a piece.
- The arm rises by itself.
- Press **B**. The piece comes out, but only if the arm is up.
- Press **X** at any time to cancel.
- An auto scores a preloaded piece and stops by itself if something fails.

*In Star Wars terms:* the intake is a tractor beam and the arm is the cargo lift. The lift doesn't move until the beam has the crate.

**Before anything moves:** put the robot on blocks, start with the arm stowed, keep hands clear, and have one person ready to disable it.

You already have two of the files: [`IntakeSubsystem`](#part-3-requests-in-sensors-decide) and [`ScorePreloadAuto`](#part-5-state-based-autonomous). Here are the other three.

### **`ArmSubsystem.java`**

```java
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
```

### **`Robot.java`**

```java
package frc.robot;

import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.ArmSubsystem.ArmPosition;
import frc.robot.subsystems.IntakeSubsystem;
import org.wpilib.driverstation.XboxController;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.telemetry.Telemetry;

public class Robot extends OpModeRobot {

    public final IntakeSubsystem intake = new IntakeSubsystem();
    public final ArmSubsystem arm = new ArmSubsystem();
    public final XboxController driver = new XboxController(0);

    // Runs every loop, after the OpMode's periodic()
    @Override
    public void robotPeriodic() {
        coordinateSubsystems();

        intake.update();
        arm.update();

        Telemetry.log("Intake/State", intake.getState().name());
        Telemetry.log("Intake/Has Piece", intake.hasPiece());
        Telemetry.log("Arm/Target", arm.getTarget().name());
        Telemetry.log("Arm/Motor Rotations", arm.getMotorRotations());
    }

    // The intake must not start by itself the next time the robot is enabled
    @Override
    public void disabledStart() {
        intake.requestIdle();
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
```

### **`DriverTeleop.java`**

```java
package frc.robot.opmodes;

import frc.robot.Robot;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.opmode.Teleop;

@Teleop(name = "Driver Teleop")
public class DriverTeleop extends PeriodicOpMode {

    private final Robot robot;

    public DriverTeleop(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void periodic() {
        if (robot.driver.getAButton()) {
            robot.intake.requestIntake();
        }
        if (robot.driver.getBButton()) {
            robot.requestScore();
        }
        if (robot.driver.getXButton()) {
            robot.intake.requestIdle();
        }
    }
}
```

Look at how short the OpMode is. It turns buttons into requests, and the rest of the robot handles the details.

### **Try This**

1. Add a `ClawSubsystem` with `open()` and `close()`. Add a rule: the claw opens only when the arm is at `SCORE`.
2. Add a second scoring height to `ArmPosition`. How will the driver choose it?
3. The piece may still touch the rollers when the sensor stops seeing it. Keep `SCORING` running for a short time after the piece is gone.

> **Full project:** [`companion/level-3/CoordinatedRobot`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/level-3/CoordinatedRobot) and, for this season's FTC robots, [`companion/level-3/CoordinatedRobotFTC`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/level-3/CoordinatedRobotFTC)

---

## **Current FTC Season**

On a Control Hub robot, the states, requests, and rules don't change. These lines do:

| In the main examples | On this season's FTC robot |
| :---- | :---- |
| `new TalonFX(...)` | `hardwareMap.get(DcMotor.class, "intake")` in the constructor |
| `motor.setThrottle(0.5)` | `motor.setPower(0.5)` |
| `beamBreak.get()` | `beamBreak.getState()` |
| Arm position in motor rotations | Arm position in encoder ticks |
| `robotPeriodic()` runs by itself | You call `robot.update()` at the end of your loop |

### **`Robot.java` (FTC)**

```java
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
```

### **`DriverTeleOp.java` (FTC)**

```java
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Driver TeleOp")
public class DriverTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                robot.intake.requestIntake();
            }
            if (gamepad1.b) {
                robot.requestScore();
            }
            if (gamepad1.x) {
                robot.intake.requestIdle();
            }

            robot.update();

            telemetry.addData("Intake State", robot.intake.getState());
            telemetry.addData("Has Piece", robot.intake.hasPiece());
            telemetry.addData("Arm Target", robot.arm.getTarget());
            telemetry.addData("Arm Ticks", robot.arm.getTicks());
            telemetry.update();
        }
    }
}
```

If you forget `robot.update()`, the state changes on the screen, but nothing moves.

The FTC versions of `IntakeSubsystem` and `ArmSubsystem` are in the [companion project](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/level-3/CoordinatedRobotFTC).

!!! note "Coach"
    <!-- category: hardware-specific gotcha -->
    **Every FTC OpMode resets the arm's encoder to zero in this example.** If auto ends with the arm up, teleop will treat "up" as stowed. Have students lower the arm before auto ends, and make "arm down before INIT" part of the match checklist.

---

## **Check Your Understanding**

Before moving on, you should be able to:

- [ ] Explain why an enum is safer than several booleans  
- [ ] Decide when a helper method is enough and a state machine is not needed  
- [ ] Draw a state diagram where every state has a way out  
- [ ] Write a `switch` that runs different code for each state  
- [ ] Write a request that is ignored in the wrong state  
- [ ] Put a rule that connects two subsystems in the right place  
- [ ] Build an auto that moves on when a sensor says so, with a timeout  
- [ ] Find a stuck state using telemetry

---

## **Quick Reference**

### **State Machine Template**

```java
public enum MechanismState {
    IDLE,
    ACTIVE
}

private MechanismState currentState = MechanismState.IDLE;

public void requestActive() {
    if (currentState == MechanismState.IDLE) {
        currentState = MechanismState.ACTIVE;
    }
}

public void update() {
    switch (currentState) {
        case IDLE:
            motor.setThrottle(0);
            break;
        case ACTIVE:
            motor.setThrottle(ACTIVE_THROTTLE);
            if (isFinished()) {
                currentState = MechanismState.IDLE;
            }
            break;
    }
}
```

### **The Order of Every Loop**

1. The OpMode reads the driver or the auto step and makes requests.
2. `Robot` applies the rules that connect subsystems.
3. Each subsystem runs `update()`.
4. Telemetry shows what happened.

---

## **What's Next?**

You now have the pattern that most competition robots are built on. In Level 4, WPILib's command-based framework takes over some of the work you did by hand here. That framework is standard in FRC, and your subsystems move into it with few changes.

| Level 3 | Level 4 | What changes |
|---|---|---|
| **Subsystem class** | A class that `extends SubsystemBase` | The structure is the same |
| **`update()`**, called from `Robot` | **`periodic()`** | The `CommandScheduler` calls it for you |
| **Requests** such as `requestIntake()` | **Commands**, started by buttons and sensors | You connect a button to an action once instead of checking it every loop |
| **Auto steps** in an enum | **Command sequences** | You list the steps in order, and the scheduler moves through them |
| **State enum** inside a subsystem | The same enum | It still works when a mechanism has several modes |

**Continue to [Level 4: FRC Basics](guide-to-java-level-4.md).**
