# **Team History with Controls**

What each FRC 3603 robot used for hardware and software, what worked, and what we learned.

## **2026 Season: Rebuilt**

Code: [CyberCoyotes/2026-Rebuilt](https://github.com/CyberCoyotes/2026-Rebuilt)

### **Preseason Goals**

- Use finite state machines within the command-based framework *where appropriate*
- Use command factories and triggers *where appropriate*, including ones driven by sensors
- Align with 2D vision (Limelight 4) in under 1 second
- Experiment with object detection on the Limelight
- Experiment with 3D pose estimation
- Grow the programming team's core knowledge, with AI tools as assistants
- Give programmers more specific assignments based on that knowledge
- Score reliably in autonomous (90% or better) with Choreo, vision, and mechanical precision, like our 2023 season
- Use more sensors to detect game pieces

### **Hardware**

- **Drivetrain:** CTRE swerve with Kraken X60 motors
- **Gyro:** CTRE Pigeon 2
- **Vision:** Limelight 4
- **Sensors:** CTRE CANrange to detect FUEL in the chute

### **Robot Mechanisms**

- **Intake:** roller on a slide that extends and retracts
- **Indexer:** conveyor and a two-motor kicker
- **Shooter:** twin flywheels with an adjustable hood

### **Software**

- **Framework:** WPILib command-based (Java), with a hardware layer for each subsystem
- **Autonomous:** Choreo paths with event markers
- **Shooter state machine:** a true finite state machine that only reports READY once the flywheel is up to speed
- **Distance-based shots:** flywheel speed and hood position looked up from the distance to the target
- **Vision:** AprilTag position estimates combined with odometry in one place

### **What Worked Well**

- The shooter state machine, which is now our model for other subsystems
- Safety checks, such as soft limits on the intake slide and a block on reversing a fast flywheel
- Keeping vision and odometry math in a single place
- Comments that explain why unusual code is correct

### **Lessons Learned**

- **Complexity must earn its place.** When we add a better way, we delete the old one.
- Log the *decisions* the code makes, not only the sensor values.
- Keep test commands out of competition code.
- Keep every value we might tune in `Constants`.

The [2026 retrospective binder](https://github.com/CyberCoyotes/2026-Rebuilt/blob/main/docs/RETROSPECTIVE_README.md) covers each subsystem in detail.

## **2025 Season: Reefscape**

### **Hardware**

- **Drivetrain:** CTRE Kraken X60 swerve (Phoenix 6, generated with Tuner X)
- **Gyro:** CTRE Pigeon 2
- **Vision:** Limelight 3 (our 2D alignment was poorly implemented)
- **Sensors:** Playing with Fusion time-of-flight (TOF) sensors for edge detection
- **Feedback:** CTRE CANdle LED controller

### **Robot Mechanisms**

- Two-stage elevator (Kraken X60, Motion Magic control)
- Articulating wrist for scoring coral and algae
- End effector that could intake and score

### **Software**

- **Framework:** WPILib command-based (Java)
- **Drivetrain:** CTRE generated swerve with Choreo for autonomous paths
- **Subsystems:** Elevator, Wrist, Effector, Vision, LEDs
- **Elevator control:** Motion Magic with positions in an enum (L1 to L4, ALGAE, TRAVEL)
- **Two operating modes:** Performance for competition and Safety for testing
- **Reef alignment:** Limelight pose and PID to line up with AprilTags
- **LED feedback:** target visible, aligned, or holding a game piece
- **Auto scoring:** a command sequence for each reef level

The command flow looked like this:

```text
IDLE
  ├── [Intake button] → INTAKING → [TOF detects piece] → HOLDING
  ├── [L1-L4 button]  → POSITIONING → [At setpoint] → READY_TO_SCORE
  └── [Score button]  → SCORING → [Piece ejected] → IDLE

HOLDING
  ├── [Align button]  → ALIGNING → [Aligned] → READY_TO_SCORE
  └── [Eject button]  → EJECTING → IDLE
```

### **What Worked Well**

- Motion Magic gave smooth, consistent elevator motion
- Enum positions replaced magic numbers and made tuning easy to track
- TOF edge detection was reliable for fine positioning, though we never finished it
- LEDs helped drivers know when they were ready to score

### **Lessons Learned**

- We considered state machines for coordinating subsystems, but a simpler approach was enough
- Writing down the Limelight alignment process in the repository helped us teach it
- Motor current could help us detect jams
- Moving from PathPlanner to Choreo went smoothly, but software and mechanical limits held back our results

### **How We Compared with Team 2056 (OP Robotics)**

| OP Robotics had | We had | The gap |
| :---- | :---- | :---- |
| State machines controlling every subsystem | Enum positions and commands | Ours worked. State machines would add rules about which moves are allowed. |
| Jam detection from motor current | Nothing | Worth adding to an intake |
| Automatic unjamming | Nothing | Would speed up cycles under defense |
| Game piece tracking during intake | TOF edge detection | Different approaches, both valid |
| Controller rumble | LEDs | An easy way to build driver confidence |

## **2024 Season**

- **Drivetrain:** MK4i swerve with CTRE Kraken motors
- **Gyro:** CTRE Pigeon 2
- **Programming:**
    - Command-based Java adapted from CTRE generated swerve
    - Better use of CTRE control modes such as Motion Magic
    - Better use of PathPlanner and Limelight
    - LEDs as driver feedback (CTRE CANdle)
    - Added a Playing with Fusion time-of-flight sensor

## **2023 Season**

- **Drivetrain:** MK4i swerve with Falcon 500 motors
- **Gyro:** CTRE Pigeon
- **Programming:**
    - Command-based Java adapted from [BearSwerve](https://github.com/6391-Ursuline-Bearbotics/BearSwerve)
    - Limited use of PathPlanner in autonomous
    - Limelight never made it to the competition robot

## **2022 Season**

- **Drivetrain:** MK3 swerve with Falcon 500 motors
- **Programming:**
    - Command-based Java adapted from SDS
    - Limited use of Limelight
    - Basic path planning in autonomous
    - PhotonVision never made it out of beta

## **2019 and Earlier**

- **Drivetrain:** mecanum, tank, rhino tracks, or omni wheels, depending on the game
- **Drive motors:** mostly CIM motors, with a switch to Falcons around 2019
- **Gyro:** NavX
- **Programming:** iterative Java
