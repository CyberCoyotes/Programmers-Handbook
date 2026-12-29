# Glossary

Terms used consistently throughout this handbook. When a word has multiple industry spellings or synonyms, the form listed here is the one used in all code examples and prose.

---

## A

**AprilTag**
A fiducial marker used on FRC and FTC fields. Cameras detect them to estimate the robot's 3D position relative to a known tag location.

**argument**
The actual value you pass to a method when you call it. In `canShoot(12.4, true)`, the arguments are `12.4` and `true`. Compare with *parameter*.

**array**
A list of values of the same type, with a fixed length. The first item is at index 0: `scores[0]`.

**assignment**
Putting a value into a variable with `=`. Read `volts = 11.9` as "volts gets 11.9." To compare two values, use `==` instead.

**autonomous** (also: *auto*)
The opening period of a match, when the robot operates without driver input. It was 20 seconds in FRC in 2026 and is 30 seconds in FTC. Check the current game manual.

---

## B

**binding**
The line of code that connects a button to a command, such as `joystick.rightBumper().whileTrue(command)`. In FRC, bindings live in `RobotContainer`.

**boolean**
A data type with only two values, `true` and `false`. Good names sound like a yes-or-no question: `hasPiece`, `isReady`.

---

## C

**CAN ID**
The number that identifies one device on the CAN bus. The number in the code must match the one set in Phoenix Tuner X.

**CANcoder**
A CTRE magnetic encoder that communicates over the CAN bus. Used to measure absolute swerve module angle in Phoenix 6 swerve drives.

**CAN bus** (Controller Area Network)
The wired network that connects the roboRIO to CTRE and REV motor controllers, the Pigeon 2 IMU, and other devices. Device IDs must be unique.

**Choreo**
A trajectory authoring app for FRC swerve drives. Exports `.traj` files that ChoreoLib reads at runtime to follow the path.

**class**
A blueprint for making objects. It lists what an object has (fields) and what it can do (methods). Each public class goes in a file with the same name.

**command** (FRC)
A unit of robot behavior in WPILib's command-based framework. Commands declare which subsystems they require and implement `initialize()`, `execute()`, `isFinished()`, and `end()`.

**command-based**
A WPILib programming paradigm where robot behavior is organized into Commands and Subsystems. Commands encode actions; the `CommandScheduler` manages their lifecycle and resolves conflicts. The primary framework used in FRC.

**`CommandScheduler`**
The WPILib singleton that runs every scheduled command once per 20 ms loop and resolves requirement conflicts between commands.

**comparison operator**
A symbol that compares two values and gives `true` or `false`: `==`, `!=`, `<`, `<=`, `>`, `>=`.

**compile**
Turning the Java you type into instructions the computer can run. A *compile error* means Java could not understand the code, so nothing ran.

**condition**
The true-or-false question inside the parentheses of an `if` or a loop, such as `batteryVolts >= 11.0`.

**constant**
A value that never changes while the program runs. In Java, it is marked `static final` and named in capitals: `MOTOR_ID`.

**constructor**
A special Java method called when a new object is created. It has the same name as the class and initializes the object's fields. In FRC, subsystem constructors typically configure motor controllers and sensors.

**CTRE** (Cross The Road Electronics)
The vendor that makes Talon FX motor controllers, CANcoders, and the Pigeon 2 IMU. Their API is called Phoenix 6 in current FRC.

---

## D

**data types**
The category of a value in Java, which determines what kind of data it can hold and what operations can be performed on it. Primitive types include `int`, `double`, and `boolean`; reference types include classes like `String` and subsystem classes.

**dead-wheel odometry**
Position tracking using unpowered wheels (contact wheels or omni wheels) connected to encoders, not affected by motor slip.

**debounce**
A technique that prevents a rapidly toggling input (e.g., a noisy sensor or button) from triggering repeated actions. WPILib's `Debouncer` requires a signal to be stable for a set duration before registering a state change.

**default command**
A command that runs on a subsystem whenever no other command requiring that subsystem is scheduled. Set with `subsystem.setDefaultCommand()`.

**double**
A data type for decimal numbers, such as `12.4`. Most sensor readings and motor speeds are doubles.

**driver station**
The FRC software application running on the driver laptop that connects to the robot's roboRIO over Wi-Fi or Ethernet. It enables/disables the robot and selects the operating mode (autonomous, teleop, or test).

---

## E

**encoder**
A sensor that measures motor or wheel rotation. Relative encoders reset on power-up; absolute encoders (e.g., CANcoder) remember position across power cycles.

**enum**
A data type with a short list of named choices, such as `IDLE`, `INTAKING`, and `HOLDING`. State machines use an enum to name their states. Taught in Level 3.

---

## F

**feedforward**
A control term calculated from a model of the mechanism (gravity, friction, velocity) rather than from sensor error. Added to PID output to reduce steady-state error.

**field**
A variable that belongs to an object and is declared at the top of its class. In `Hopper`, `fuelCount` is a field.

**field-relative**
Describes drive commands or poses defined in the fixed coordinate frame of the field, not the robot. "Forward" always means toward the opposing alliance wall.

**for loop**
A loop that repeats a known number of times: `for (int i = 0; i < 5; i++)`.

**FRC** (FIRST Robotics Competition)
The senior-level FIRST program. Uses WPILib, Java or C++, and 120-pound robots competing in a 54×27 ft field.

**FTC** (FIRST Tech Challenge)
The middle-school/high-school FIRST program. Uses the FTC SDK, Java, and 18×18 in robots competing in a 12×12 ft field.

---

## G

**gamepad** (also: *controller*)
The driver input device. FTC: any Android-compatible USB gamepad via the Driver Hub. FRC: Xbox-compatible controller via a USB port on the Driver Station laptop.

---

## H

**hardwareMap**
The FTC SDK object used to retrieve hardware devices by name. Example: `hardwareMap.get(DcMotor.class, "intake")`. The name must match the robot configuration exactly.

**helper method**
A small method that answers one question or does one small job, so other code is easier to read. Example: `hasPiece()`. Taught in Level 2.

---

## I

**if/else**
Code that chooses what to do. The `if` block runs when its condition is true, and the `else` block runs when it is not.

**IMU** (Inertial Measurement Unit)
A sensor that measures rotation rate and acceleration. The Pigeon 2 (FRC) and built-in REV Control Hub IMU (FTC) provide heading data used by odometry and field-relative drive.

**increment**
To add one to a variable. `count++` is short for `count = count + 1`.

**int**
A data type for whole numbers, such as `3603`. Dividing two ints throws away the decimal part.

**iterative-based**
A WPILib programming style where the robot class overrides `autonomousPeriodic()`, `teleopPeriodic()`, and similar methods called repeatedly in a loop. An alternative with less abstraction than the command-based framework, but requires manual state management for complex behaviors.

---

## K

**Kalman filter**
A statistical algorithm that blends multiple noisy measurements (e.g., wheel odometry + vision) weighted by their expected noise. `SwerveDrivePoseEstimator` uses one internally.

**Kraken X60**
A brushless motor made by WestCoast Products / Vex. Paired with a Talon FX motor controller. The primary drive and mechanism motor in current CTRE-stack FRC robots.

---

## L

**latency compensation**
Adjusting a vision pose measurement for the time it took the camera to capture and process the frame, so the correction is applied to the robot's past position rather than its current position.

**Limelight**
A smart camera system for FRC/FTC. The Limelight 4 (with Hailo coprocessor) performs AprilTag 3D pose estimation onboard and publishes results via NetworkTables.

**`LinearOpMode`**
The FTC SDK base class for programs that run top-to-bottom, with a loop you write yourself. Most current FTC programs use it. WPILib's OpMode framework has no equivalent.

**logical operator**
A symbol that works on true-or-false values: `&&` (and), `||` (or), `!` (not).

**loop**
Code that repeats. See *for loop* and *while loop*.

---

## M

**mechanism** (avoid in handbook prose)
Generic term for a robot mechanism. The handbook prefers *subsystem* to match WPILib naming.

**MegaTag2**
Limelight's multi-tag, IMU-assisted pose solving mode. Produces a tighter XY estimate than single-tag solving. Do not trust its rotation output — use the gyro directly.

**method**
A named block of code in a Java class that performs a specific task. Defined with a return type, a name, and optional parameters. In FRC subsystems, methods like `intake()` or `stop()` express the robot's intent.

---

## O

**object**
An instance of a Java class that bundles data (fields) and behavior (methods). In FRC, every subsystem, command, and hardware device is an object created from its respective class.

**odometry**
Estimating the robot's field position by integrating wheel encoder and gyro readings over time. Accumulates error; corrected by vision in Level 6.

**OpMode**
One program you can pick on the Driver Station, marked as teleop, autonomous, or a utility. FTC has always used OpModes, and WPILib added them in 2027. Taught in Level 2.

---

## P

**parameter**
A variable in a method's parentheses that receives an input. In `canShoot(double volts, boolean hasPiece)`, the parameters are `volts` and `hasPiece`. Compare with *argument*.

**`periodic()`**
A method WPILib calls about every 20 ms. An OpMode has one, and so does every command-based subsystem. Level 3 calls the subsystem version `update()`. It must finish quickly and never wait.

**Phoenix 6**
CTRE's current Java API for Talon FX, CANcoder, and Pigeon 2. Uses control-request objects (`DutyCycleOut`, `PositionVoltage`) passed to `motor.setControl()`.

**Pigeon 2**
A CTRE IMU that provides heading and rotation rate via CAN. Used as the gyro source for swerve odometry and field-relative drive.

**pose** (also: *Pose2d*)
A robot's position and heading on the field, represented as `(x meters, y meters, rotation)`. The WPILib class is `Pose2d`.

**private**
Only code inside the same class can use it. Fields are usually private so that other code cannot change them by accident.

**`ProfiledPIDController`**
A WPILib PID controller with a built-in `TrapezoidProfile` that limits commanded velocity and acceleration, preventing mechanical shock on position-controlled mechanisms.

**public**
Any code can use it. The methods a class offers to other classes are public.

---

## R

**requirement**
The subsystem a command declares it needs exclusive access to. The `CommandScheduler` prevents two commands from requiring the same subsystem simultaneously. Set via `addRequirements()` or the subsystem argument to factory methods.

**return**
Sends a value back from a method to the code that called it, and ends the method.

**`RobotContainer`**
The WPILib class where subsystems are instantiated and button bindings are configured. Created once by the framework at startup.

---

## S

**standard deviation** (in pose estimation)
A measure of sensor noise passed to `addVisionMeasurement()`. Lower values mean "trust this source more." Never trust vision rotation — pass a large value (e.g., 9999) for that axis.

**state machine**
A programming pattern where a system is always in exactly one state (e.g., `IDLE`, `INTAKING`, `HOLDING`), and transitions between states are triggered by conditions or events.

**static**
Belongs to the class itself instead of to one object. `main` is static, and so are constants.

**String**
A data type for text, written in double quotes: `"Baby Taz"`. The S is a capital letter.

**subsystem**
A class that owns all hardware for one robot mechanism and exposes intent-based methods (`intake()`, `stop()`). In Levels 2 and 3 it is a plain class. In command-based code, it extends `SubsystemBase`.

**swerve drive**
A drivetrain where each wheel module can rotate independently, allowing the robot to translate in any direction while facing any heading.

**`SwerveDrivePoseEstimator`**
A WPILib class that fuses wheel odometry with periodic vision corrections using a Kalman filter. Drop-in replacement for `SwerveDriveOdometry` when vision is available.

**syntax**
The spelling and punctuation rules of a programming language. A missing semicolon is a syntax error.

---

## T

**Talon FX**
A CTRE brushless motor controller with a built-in encoder, compatible with Kraken X60 and Falcon 500 motors. Controlled via Phoenix 6 in current FRC.

**teleop**
The 2:15 driver-controlled period of an FRC match (or 1:30 in FTC) following autonomous.

**telemetry**
Data sent from the robot to a screen, used for debugging and driver feedback. FTC shows it on the Driver Hub. In FRC, use a dashboard such as Elastic or AdvantageScope.

**throttle**
How hard a motor is told to run, from `-1.0` (full reverse) to `1.0` (full forward). WPILib 2027 uses `setThrottle()`. Older code uses `set()`, and the FTC SDK uses `setPower()`.

**`TrapezoidProfile`**
A WPILib motion profile that limits acceleration and velocity to produce a smooth trapezoidal velocity curve, preventing mechanical shock on position-controlled mechanisms.

**`Trigger`**
A WPILib class representing a boolean condition (button press, sensor reading, etc.) that can schedule commands when it becomes active or inactive. Composed with `.whileTrue()`, `.onTrue()`, `.toggleOnTrue()`, etc.

---

## V

**variable**
A named storage location in Java that holds a value of a specific data type. Variables can be local (inside a method), instance fields (belonging to an object), or static (shared across all instances of a class).

**vendor dependency** (also: *vendordep*)
A JSON file that tells the WPILib Gradle build where to download a third-party library (CTRE Phoenix 6, ChoreoLib, etc.). Placed in `vendordeps/` in the project root.

**vision dropout**
A period when the camera cannot detect any AprilTags. The pose estimator falls back to wheel odometry automatically; vision corrections resume when tags reappear.

**void**
The return type of a method that does something but gives nothing back, such as `stopRoller()`.

---

## W

**while loop**
A loop that repeats for as long as its condition stays true. Do not use one to wait on a robot, because it freezes the rest of the code.

**WPILib**
The official Java/C++ library for FRC robot programming. Provides the command-based framework, hardware abstractions, mathematics utilities, and simulation tools used in Levels 4–6.
