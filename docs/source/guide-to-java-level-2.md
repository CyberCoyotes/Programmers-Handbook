# **Guide to Java \- Level 2: Robot Code Organization**

## **Who Is This For?**

FTC and FRC students who have completed **Level 1: Java Foundations** or the [Java Challenges](challenges.md). You know variables, methods, and classes. Now you'll use them to organize a robot.  
**Prerequisites:** Java basics (Level 1 or equivalent: a class, self-taught, or prior experience)  
**Time to Complete:** 2-3 weeks alongside robot build  
**Reference:** [Glossary](glossary.md)

By the end, you'll have written a robot program with one working mechanism, a teleop mode, and a first autonomous mode.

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
    class L2 here
```

You are at Level 2, outlined in red.

## **Which Robot Are You Using?**

FTC and FRC robots are organized the same way, so the lessons are for everyone. The main examples use WPILib 2027 on a Systemcore robot. Check this table before you type any code:

| Your robot | What to do |
| :---- | :---- |
| 2027 FRC robot (Systemcore) | Use the main examples |
| This season's FTC robot (Control Hub) | Read Parts 1-6 for the ideas, then type the code in [Current FTC Season](#current-ftc-season) |
| Baby Taz or another roboRIO robot | Read for the ideas. The names are different, and [Same Job, Different Names](#same-job-different-names) shows how. |

!!! warning "2027 code is still in beta"
    These examples were checked against the WPILib `2027.1-1.1-beta` source on December 28, 2026. Names can still change before the final release.

??? info "What about FTC on Systemcore?"
    <!-- category: ecosystem convergence -->
    FTC teams [can compete with Systemcore starting in the 2027-28 season](https://www.firstinspires.org/community-blog/control-system-update-first-tech-challenge-edition). The current system stays legal through at least 2030-31.

    We have not found a FIRST page that says which code framework FTC teams will use on it. WPILib's [OpMode design](https://github.com/wpilibsuite/allwpilib/blob/v2027.1-1.1-beta/design-docs/opmodes.md) was written with both FTC and FRC teams in mind, so it is our best guess. The ideas in this level carry over either way.

---

## **Part 1: The Four Parts of a Robot Program**

You could put a whole robot in one file. It works for a week. Then someone asks where the intake speed is set, and nobody can find it.

Instead, give each job its own place:

```mermaid
%%{init: {"flowchart": {"rankSpacing": 30, "padding": 8}}}%%
flowchart LR
    A["<div style='width:110px'>OpMode<br/>what the driver<br/>picks</div>"]
    B["<div style='width:110px'>Robot<br/>owns the<br/>subsystems</div>"]
    C["<div style='width:110px'>Subsystem<br/>one<br/>mechanism</div>"]
    D["<div style='width:110px'>Hardware<br/>motors and<br/>sensors</div>"]

    A --> B --> C --> D
```

| Part | Its job | Example |
| :---- | :---- | :---- |
| **OpMode** | Decides what the robot should do right now | `DriverTeleop`, `ScorePreloadAuto` |
| **Robot** | Creates each subsystem once and shares it | `Robot` |
| **Subsystem** | Controls one mechanism | `IntakeSubsystem` |
| **Hardware** | Moves and measures | A motor, a beam break sensor |

Each part talks only to the next one. An OpMode says "intake." It never says "motor 20, 50% power."

In a project, that looks like this:

```text
src/main/java/frc/robot/
├── Robot.java
├── opmodes/
│   ├── DriverTeleop.java
│   └── ScorePreloadAuto.java
└── subsystems/
    └── IntakeSubsystem.java
```

The first line of every Java file names its folder, such as `package frc.robot.subsystems;`. If your project starts with something other than `frc.robot`, use that instead.

!!! note "Coach"
    <!-- category: real-robot demo opportunity -->
    **Act it out before you code it.** Give four students the four jobs. The OpMode student may only talk to Robot, and only the Subsystem student may touch the motor. Ask for "intake," then ask for "stop." Then ask who has to change if the motor is replaced. Only one person raises a hand, and that is the reason for the whole structure.

**Try this:** List the mechanisms on your robot. Each one will become a subsystem. Then write two things that each one does.

---

## **Part 2: A Subsystem Owns Its Hardware**

Start with an intake that has one motor. The class has two kinds of code: the hardware it owns, and methods that say what the intake can do.

```java
package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.hardware.bus.CANPort;

public class IntakeSubsystem {

    private static final int MOTOR_ID = 20;  // match Tuner X
    private static final double INTAKE_THROTTLE = 0.5;
    private static final double EJECT_THROTTLE = -0.5;

    private final CANBus canBus = new CANBus(CANPort.CAN_S2);
    private final TalonFX motor = new TalonFX(MOTOR_ID, canBus);

    public void intake() {
        motor.setThrottle(INTAKE_THROTTLE);
    }

    public void eject() {
        motor.setThrottle(EJECT_THROTTLE);
    }

    public void stop() {
        motor.setThrottle(0);
    }
}
```

Look at three things:

- **The motor is `private`.** No other file can change it by surprise.
- **The methods say what the robot does.** `intake()` still makes sense if you replace the motor next week.
- **The numbers have names.** To change the intake speed, you change one line at the top.

**Throttle** runs from `-1.0` (full reverse) through `0` (stop) to `1.0` (full forward).

### **FTC and FRC Differ in the Hardware Lines**

The biggest difference between an FTC subsystem and an FRC subsystem is the lines that touch hardware:

| Motor and controller | Create it | Run it at half speed |
| :---- | :---- | :---- |
| Kraken, Systemcore | `new TalonFX(20, new CANBus(CANPort.CAN_S2))` | `motor.setThrottle(0.5)` |
| Kraken, roboRIO (2026) | `new TalonFX(20)` | `motor.set(0.5)` |
| FTC motor, REV Expansion Hub plugged into Systemcore | `new ExpansionHubMotor(0, 0)` | `motor.setThrottle(0.5)` |
| FTC motor, Control Hub (this season) | `hardwareMap.get(DcMotor.class, "intake")` | `motor.setPower(0.5)` |

FTC's new motor, the [A301](https://www.firstinspires.org/community-blog/introducing-the-first-a301), is not in the table. The WPILib 2027 beta we checked has no class for it.

!!! note "Coach"
    <!-- category: common student misconception -->
    **Watch for a public `setPower(double)` on a subsystem.** It looks flexible, but it moves the decision about speed back into the OpMode. Ask the student, "What does the robot do when you call this?" If the answer is a number, the method needs a better name.

**Try this:** Add a `slowIntake()` method that runs the motor at 25%. Give the number a name.

---

## **Part 3: Robot Creates Everything Once**

Each real motor should have exactly one object in your code. `Robot` is where you make them:

```java
package frc.robot;

import frc.robot.subsystems.IntakeSubsystem;
import org.wpilib.driverstation.XboxController;
import org.wpilib.framework.OpModeRobot;

public class Robot extends OpModeRobot {

    public final IntakeSubsystem intake = new IntakeSubsystem();
    public final XboxController driver = new XboxController(0);
}
```

`extends OpModeRobot` means your class starts with everything WPILib already wrote for running a robot. You add the parts that belong to *your* robot.

The subsystem is `public` so that every OpMode can use it. The motor inside is still `private`.

The `0` is the controller's port number in the Driver Station. If you do not have an Xbox controller, WPILib also has a general `Gamepad` class.

!!! note "Coach"
    <!-- category: common student misconception -->
    **"Why can't I write `new IntakeSubsystem()` in my OpMode?"** Then two objects would control one motor, and each would give it different orders. Teleop and auto should share the one that `Robot` made. Expect this question again in Level 4, where the scheduler depends on it.

**Try this:** Suppose your robot also has an arm. Write the one line you would add to `Robot`.

---

## **Part 4: An OpMode Is What the Driver Picks**

An **OpMode** is one program that you choose on the Driver Station. A robot can have many: a teleop, several autos, and a test for the pit. They all share the same `Robot`.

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
            robot.intake.intake();
        } else if (robot.driver.getBButton()) {
            robot.intake.eject();
        } else {
            robot.intake.stop();
        }
    }

    @Override
    public void end() {
        robot.intake.stop();
    }
}
```

### **Breaking It Down**

**1\. The annotation puts it on the Driver Station.**

| Annotation | Where it appears |
| :---- | :---- |
| `@Teleop` | Driver-controlled modes |
| `@Autonomous` | Autonomous modes |
| `@Utility` | Tests and tools for the pit |

**2\. The constructor receives the robot.** WPILib makes your OpMode when you select it and hands it the one `Robot`. You save it in a field so that the other methods can use it.

**3\. WPILib calls your methods at the right time.** You never call them yourself.

| Method | When it runs | Use it to |
| :---- | :---- | :---- |
| Constructor | You select the OpMode | Save the robot |
| `start()` | Once, when the robot is enabled | Restart a timer |
| `periodic()` | Every 20 ms while enabled | Read the controller and act |
| `end()` | Once, when the robot is disabled or the mode changes | Stop the motors |

### **Reading the Controller**

```java
// Buttons are true or false
boolean aPressed = robot.driver.getAButton();
boolean bumperPressed = robot.driver.getRightBumperButton();

// Sticks are -1.0 to 1.0, and pushing forward is NEGATIVE
double forward = -robot.driver.getLeftY();
double turn = robot.driver.getRightX();

// Triggers are 0.0 to 1.0
double trigger = robot.driver.getRightTrigger();
```

!!! note "Coach"
    <!-- category: hardware-specific gotcha -->
    **Pushing a stick forward returns a negative number, in FTC and in FRC.** Every student finds this the first time they push forward and the robot drives backward. Let them find it. Then show the one-character fix: the minus sign in `-robot.driver.getLeftY()`.

**Try this:** Bind your `slowIntake()` method to the Y button. Where in the `if/else` chain does it go? What happens if the driver holds A and Y together?

---

## **Part 5: The Loop Never Waits**

`periodic()` runs about 50 times every second. Each time, it looks at the world, gives the motors an order, and finishes. Then it does that again.

So a loop method must finish quickly. This one doesn't:

```java
// Do not do this
@Override
public void periodic() {
    if (robot.driver.getAButton()) {
        while (robot.intake.noPiece()) {
            robot.intake.intake();   // stuck here until a piece arrives
        }
        robot.intake.stop();
    }
}
```

If a piece never arrives, this loop never ends. The robot stops reading the controller, so the driver can't steer or let go of the button. A `sleep()` or a delay causes the same problem.

Let the 20 ms loop do the repeating, and ask the question once each time through:

```java
// Do this
@Override
public void periodic() {
    if (robot.driver.getAButton() && robot.intake.noPiece()) {
        robot.intake.intake();
    } else {
        robot.intake.stop();
    }
}
```

**Replace "wait until" with "check every time."** This is the biggest change from the programs you wrote in Level 1. You'll add `noPiece()` to the intake in the capstone.

!!! note "Coach"
    <!-- category: let them fail here -->
    **Let them freeze a robot that is safely on blocks.** Have the student run the `while` version with no game piece, then try to use another button. Ask, "Which line is the robot on right now?" Keep a hand on the disable key. This is worth five minutes, because a frozen loop is the bug behind many "the robot stopped responding" reports.

### **Seeing Inside the Loop: Telemetry**

Telemetry sends values from the robot to your dashboard. `robotPeriodic()` is a good place for it, because it runs every loop, even while the robot is disabled:

```java
@Override
public void robotPeriodic() {
    Telemetry.log("Intake/Has Piece", intake.hasPiece());
}
```

That means you can wave a game piece in front of the sensor and watch the value change before you enable the robot.

**Try this:** Log the driver's left stick value. Push the stick forward and check the sign.

---

## **Part 6: A First Autonomous**

An autonomous mode has the same shape as teleop. The difference is who makes the decisions: a timer or a sensor instead of a driver.

This one pushes out a game piece that was loaded before the match:

```java
package frc.robot.opmodes;

import frc.robot.Robot;
import org.wpilib.opmode.Autonomous;
import org.wpilib.opmode.PeriodicOpMode;
import org.wpilib.system.Timer;

@Autonomous(name = "Score Preload")
public class ScorePreloadAuto extends PeriodicOpMode {

    private static final double EJECT_SECONDS = 1.0;

    private final Robot robot;
    private final Timer timer = new Timer();

    public ScorePreloadAuto(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void start() {
        timer.restart();
    }

    @Override
    public void periodic() {
        if (timer.hasElapsed(EJECT_SECONDS)) {
            robot.intake.stop();
        } else {
            robot.intake.eject();
        }
    }

    @Override
    public void end() {
        robot.intake.stop();
    }
}
```

There is no `sleep(1000)`. `start()` restarts the timer. Then every loop asks, "Has one second passed yet?"

### **Why Time-Based Autos Break**

A timer does not know what happened. If the piece jams, the auto still stops after one second. If you drive for two seconds, you go farther on a full battery than on a tired one.

A sensor can tell you what really happened. In Level 3 you'll build an auto that uses sensors to move from step to step. Smooth driving paths come in [Level 5](guide-to-java-level-5.md).

!!! note "Coach"
    <!-- category: let them fail here -->
    **Let them use a time-based auto and watch it miss.** Run it on a full battery, then on a tired one, and mark both results with tape. Then ask, "What could the robot have measured?" That question leads students to sensors without a lecture.

**Try this:** Change the auto so that it stops when the piece is gone *or* when one second has passed, whichever comes first.

---

## **Capstone: An Intake That Knows When It's Full**

Put all four parts together. Your intake gets a **beam break**, a sensor that notices when something blocks its light.

**The task:**

- Hold **A** to intake. The motor stops by itself when a piece arrives.
- Hold **B** to eject.
- Let go of both, and the intake stops.
- The dashboard shows whether the robot has a piece.
- An autonomous mode ejects a preloaded piece.

**Before anything moves:** put the robot on blocks, keep hands and sleeves clear, and have one person ready to disable it.

### **`IntakeSubsystem.java`**

The new idea is a **helper method**, `hasPiece()`. It turns a confusing sensor reading into a question anyone can read.

```java
package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.hardware.discrete.DigitalInput;

public class IntakeSubsystem {

    private static final int MOTOR_ID = 20;          // match Tuner X
    private static final int BEAM_BREAK_PORT = 0;
    private static final double INTAKE_THROTTLE = 0.5;
    private static final double EJECT_THROTTLE = -0.5;

    private final CANBus canBus = new CANBus(CANPort.CAN_S2);
    private final TalonFX motor = new TalonFX(MOTOR_ID, canBus);
    private final DigitalInput beamBreak = new DigitalInput(BEAM_BREAK_PORT);

    // --- What the intake can do ---
    public void intake() {
        if (hasPiece()) {
            stop();  // already full, so protect the piece and the motor
        } else {
            motor.setThrottle(INTAKE_THROTTLE);
        }
    }

    public void eject() {
        motor.setThrottle(EJECT_THROTTLE);
    }

    public void stop() {
        motor.setThrottle(0);
    }

    // --- What the intake knows ---
    public boolean hasPiece() {
        return !beamBreak.get();  // the sensor reads false when the beam is blocked
    }

    public boolean noPiece() {
        return !hasPiece();
    }
}
```

The `!` matters. This sensor reads `true` when its light gets through, which means there is *no* piece. The helper hides that detail in one place, so nobody else has to remember it.

### **`Robot.java`**

```java
package frc.robot;

import frc.robot.subsystems.IntakeSubsystem;
import org.wpilib.driverstation.XboxController;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.telemetry.Telemetry;

public class Robot extends OpModeRobot {

    public final IntakeSubsystem intake = new IntakeSubsystem();
    public final XboxController driver = new XboxController(0);

    // Runs every loop, whether the robot is enabled or disabled
    @Override
    public void robotPeriodic() {
        Telemetry.log("Intake/Has Piece", intake.hasPiece());
    }
}
```

### **The OpModes**

Use `DriverTeleop` from [Part 4](#part-4-an-opmode-is-what-the-driver-picks) and `ScorePreloadAuto` from [Part 6](#part-6-a-first-autonomous). **They do not change.** You added a sensor, and only the subsystem had to know how it works.

### **Try This**

1. Make the controller rumble or a light turn on when `hasPiece()` is true.
2. Add a `@Utility` OpMode that runs the intake slowly so you can test it in the pit.
3. Add a "hold" mode that runs the motor gently while the robot has a piece. How many `if` statements does it take before the code gets hard to follow? Keep your answer for Level 3.

> **Full project:** [`companion/level-2/IntakeRobot`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/level-2/IntakeRobot) and, for this season's FTC robots, [`companion/level-2/IntakeRobotFTC`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/level-2/IntakeRobotFTC)

---

## **Current FTC Season**

This season's FTC robots use a Control Hub and the FTC SDK. The four parts are the same. Three things are different:

- **`hardwareMap`** finds a motor by name instead of by ID number.
- **`LinearOpMode`** has one method, `runOpMode()`, and you write the loop yourself.
- **`gamepad1`** is ready to use. You do not create it.

Your files go in `TeamCode/src/main/java/org/firstinspires/ftc/teamcode`, with a `subsystems` folder inside.

### **`IntakeSubsystem.java` (FTC)**

```java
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
```

!!! note "Coach"
    <!-- category: hardware-specific gotcha -->
    **Hardware names are case-sensitive and must match exactly.** `"intake"`, `"Intake"`, and `"intake "` are three different names. Check the robot configuration on the Driver Hub together before each session with new students.

### **`Robot.java` (FTC)**

The FTC SDK does not come with a `Robot` class, so you write a small one:

```java
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;

public class Robot {

    public final IntakeSubsystem intake;

    public Robot(HardwareMap hardwareMap) {
        intake = new IntakeSubsystem(hardwareMap);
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
        // Runs once, when you press INIT
        Robot robot = new Robot(hardwareMap);

        waitForStart();

        // Runs over and over, from START until STOP
        while (opModeIsActive()) {
            if (gamepad1.a) {
                robot.intake.intake();
            } else if (gamepad1.b) {
                robot.intake.eject();
            } else {
                robot.intake.stop();
            }

            telemetry.addData("Has Piece", robot.intake.hasPiece());
            telemetry.update();
        }

        robot.intake.stop();
    }
}
```

!!! note "Coach"
    <!-- category: common student misconception -->
    **Two lines get forgotten most.** Without `while (opModeIsActive())`, the code reads the gamepad once and the program ends. Without `telemetry.update()`, the Driver Hub shows nothing, and students think the sensor is broken. Ask, "How many times does this line run?" before you point at the fix.

### **`ScorePreloadAuto.java` (FTC)**

```java
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Score Preload")
public class ScorePreloadAuto extends LinearOpMode {

    private static final double EJECT_SECONDS = 1.0;

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);
        ElapsedTime timer = new ElapsedTime();

        waitForStart();
        timer.reset();

        while (opModeIsActive()) {
            if (timer.seconds() >= EJECT_SECONDS) {
                robot.intake.stop();
            } else {
                robot.intake.eject();
            }
        }
    }
}
```

You'll see `sleep(1000)` in many FTC autos. It works in a `LinearOpMode`, but nothing else in your loop can run while it waits. The timer version keeps the loop going, and it is the version that carries over to WPILib.

### **Driving**

Declare `leftMotor` and `rightMotor`, get them from the `hardwareMap`, and reverse one side with `setDirection`. Then put this inside the loop:

```java
// Arcade drive: left stick drives, right stick turns
double drive = -gamepad1.left_stick_y;  // forward is negative, so flip it
double turn = gamepad1.right_stick_x;

leftMotor.setPower(drive + turn);
rightMotor.setPower(drive - turn);
```

### **FTC Quick Reference**

```java
// Motors
motor.setPower(0.5);    // -1.0 to 1.0
motor.setDirection(DcMotor.Direction.REVERSE);
motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

// Servos
Servo servo = hardwareMap.get(Servo.class, "claw");
servo.setPosition(0.5); // 0.0 to 1.0

// Gamepad
gamepad1.a              // true or false
gamepad1.left_stick_y   // -1 to 1, forward is negative
gamepad1.left_trigger   // 0 to 1
gamepad1.dpad_up        // true or false

// Telemetry
telemetry.addData("Label", value);
telemetry.update();     // sends it to the screen
```

---

## **Same Job, Different Names**

You'll meet three ways to run robot code. They do the same jobs at the same moments:

| Moment | OpMode (WPILib 2027) | `TimedRobot` (Baby Taz, 2026) | `LinearOpMode` (FTC SDK) |
| :---- | :---- | :---- | :---- |
| Create the hardware | Fields in `Robot` | Fields in `Robot` | First lines of `runOpMode()` |
| The mode begins | `start()` | `teleopInit()` | After `waitForStart()` |
| Every loop | `periodic()` | `teleopPeriodic()` | Inside `while (opModeIsActive())` |
| The mode ends | `end()` | `teleopExit()` | After the `while` loop |

`TimedRobot` is still supported in 2027, where `teleopInit()` becomes `teleopStart()` and `teleopExit()` becomes `teleopEnd()`. It is also what WPILib's command-based templates use, so you'll see it in Level 4.

---

## **Check Your Understanding**

Before moving on, you should be able to:

- [ ] Name the four parts of a robot program and the job of each one  
- [ ] Write a subsystem with a private motor and methods named for what the robot does  
- [ ] Explain why `Robot` creates each subsystem only once  
- [ ] Write a teleop OpMode that reads a button and calls a subsystem  
- [ ] Explain why `periodic()` must never wait  
- [ ] Write a helper method such as `hasPiece()`  
- [ ] Use a timer in an autonomous mode without `sleep()`  
- [ ] Show a sensor value with telemetry

---

## **Quick Reference**

### **Subsystem Template**

```java
public class MySubsystem {
    private final CANBus canBus = new CANBus(CANPort.CAN_S2);
    private final TalonFX motor = new TalonFX(MOTOR_ID, canBus);

    public void doTheThing() {
        motor.setThrottle(THING_THROTTLE);
    }

    public void stop() {
        motor.setThrottle(0);
    }
}
```

### **OpMode Template**

```java
@Teleop(name = "Name Here")
public class MyTeleop extends PeriodicOpMode {
    private final Robot robot;

    public MyTeleop(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void start() { }     // once, when enabled

    @Override
    public void periodic() { }  // every 20 ms while enabled

    @Override
    public void end() { }       // once, when disabled
}
```

### **Timer**

```java
timer.restart();
timer.hasElapsed(1.0)   // true after one second
```

---

## **What's Next?**

`hasPiece()` is one true-or-false question, and it works well. Most robots grow past that. Soon you want `isHolding`, `isScoring`, and `isJammed`, and they start to disagree with each other. Level 3 solves that problem.

| What you built in Level 2 | What it becomes in Level 3 |
|---|---|
| `if/else` on buttons | Requests, such as `requestIntake()` |
| `hasPiece()` | The signal that moves the intake from one state to the next |
| Several booleans | One enum, so the robot is always in exactly one state |
| A timed auto | An auto that moves on when a sensor says it is ready |

**Continue to [Level 3: State Machines](guide-to-java-level-3.md).** After that, [Level 4](guide-to-java-level-4.md) turns these same subsystems into command-based code.
