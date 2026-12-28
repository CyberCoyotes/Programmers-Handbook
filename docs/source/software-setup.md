# **Guide: Software Setup and Tech Support**

## **Who Is This For?**

Anyone setting up a programming laptop or a Driver Station laptop for FRC 3603. Set up the laptop once per season, then check for updates during build season.

!!! warning "2027 is a new control system"
    Starting with the 2027 season, FRC robots [must use Systemcore](https://www.firstinspires.org/community-blog/2026-systemcore-pricing-and-availability) instead of the roboRIO. The software for each is different, so **check which robot you are working on first**:

    | Robot | Controller | Follow |
    | :---- | :---- | :---- |
    | 2027 competition robot | Systemcore | [2027 Setup](#2027-setup-systemcore) |
    | 2026 Rebuilt, Baby Taz, and older robots | roboRIO | [2026 Setup](#2026-setup-roborio) |

    One laptop can hold both. WPILib installs each year in its own folder.

## **2027 Setup (Systemcore)**

*Versions checked December 28, 2026.* The 2027 tools are still in beta before Kickoff on January 9, 2027. Expect new releases at Kickoff, and use the newest version that the links below offer.

### **Step 1: Install the Required Software**

Every programming laptop needs all three. A laptop that is only a Driver Station needs the first one.

| What | Why | Link |
| :---- | :---- | :---- |
| FIRST Driver Station | Enables and controls the robot. Replaces the NI Driver Station from FRC Game Tools. | [FIRST Driver Station releases](https://github.com/wpilibsuite/FirstDriverStation-Public/releases) |
| WPILib 2027 | Writes and deploys robot code. Includes VS Code, Java, AdvantageScope, and Elastic. | [WPILib installation guide](https://docs.wpilib.org/en/latest/docs/zero-to-motion/wpilib-setup.html) |
| Phoenix Tuner X | Configures and updates CTRE motors, CANcoders, Pigeon, and CANivore. | [Current 2027 download](https://github.com/wpilibsuite/SystemcoreTesting/blob/main/CTR-Phoenix.md#downloads) |

WPILib 2027 needs 64-bit Windows 11, macOS 15 or newer, or a recent Linux (Ubuntu 26.04 or Debian 13). Windows 10 is no longer supported.

Open the copy of VS Code named **2027 WPILib VS Code**. A regular VS Code install does not have the robot tools.

### **Step 2: Update Systemcore**

The Systemcore image, WPILib, and the Driver Station have to match. WPILib `2027.1-1.0-beta` needs the Systemcore `2027.1.0-beta` image and the Driver Station `2027.1.0-beta`. The [compatibility table](https://github.com/wpilibsuite/SystemcoreTesting#software-compatibility) shows which versions go together.

1. Download the `.llupdate` file for your unit from the [Systemcore releases page](https://github.com/LimelightVision/systemcore-os-public/releases/latest).
2. Connect to Systemcore by USB-C, Ethernet, or Wi-Fi, then open `http://robot.local`.
3. Open the configuration page, scroll to the OS update section, select the file, and flash it.
4. Set the team number to **3603** on the same page.
5. Enter **3603** in the FIRST Driver Station settings. The two should connect.

The [WPILib imaging guide](https://docs.wpilib.org/en/latest/docs/zero-to-motion/imaging-your-systemcore.html) has more detail.

The robot radio also needs new firmware and programming each season. See the radio step in WPILib's [guide for returning teams](https://docs.wpilib.org/en/latest/docs/yearly-overview/returning-quickstart.html).

### **Step 3: Update Device Firmware**

Open Phoenix Tuner X and update every CTRE device. Phoenix 6 `27.0.0-beta-1` needs `27.0.x` firmware on every device.

- Kraken and Falcon motors
- CANcoders
- Pigeon 2
- CANivore, CANdle, and CANrange

!!! warning "Update the software and firmware together"
    Phoenix 6 for 2027 does not run on a roboRIO. Leave 2026 firmware on the devices of any robot that still runs 2026 code.

If a robot uses REV parts (NEO motors, SPARK controllers, or a PDH), update them with the [REV Hardware Client](https://docs.revrobotics.com/rev-hardware-client/).

### **Step 4: Add Vendor Libraries**

A vendor library (or *vendordep*) is the code a manufacturer provides for its hardware. Every new project needs them added again, and so does a project imported from last year.

1. Open the project in 2027 WPILib VS Code.
2. Open the WPILib vendor dependencies view and install the libraries you need.
3. Build the project to confirm they work.

| Library | Used for | Works with the 2027 beta? |
| :---- | :---- | :---- |
| CTRE Phoenix 6 | Motors, swerve, Pigeon, CANcoders | Yes (`27.0.0-beta-1`) |
| AdvantageKit | Logging and replay | Yes (`27.0.0-beta-1`) |
| Limelight | Vision | Yes, included in WPILib 2027 |
| ChoreoLib | Autonomous paths | **Not yet** |
| PathPlannerLib | Autonomous paths (alternative) | **Not yet** |

Vendors release updates often in January. Check the [third-party library table](https://github.com/wpilibsuite/SystemcoreTesting#third-party-library-compatibility-by-wpilib-version) before you decide something is broken. For full instructions, see [3rd Party Libraries](https://docs.wpilib.org/en/latest/docs/software/vscode-overview/3rd-party-libraries.html).

### **Step 5: Install Other Tools as Needed**

| Tool | Purpose | Link |
| :---- | :---- | :---- |
| GitHub Desktop | Commit, push, and pull code without the command line | [GitHub Desktop](https://desktop.github.com/) |
| Choreo | Autonomous path planning (our primary tool) | [Choreo releases](https://github.com/SleipnirGroup/Choreo/releases) |
| PathPlanner | Autonomous path planning (alternative) | [PathPlanner](https://pathplanner.dev/) |
| Limelight Hardware Manager | Flash a Limelight or Systemcore over USB | [Limelight downloads](https://limelightvision.io/pages/downloads) |

BLine is a newer path planner we have looked at but do not use on a robot: [BLine-GUI](https://github.com/edanliahovetsky/BLine-GUI/releases) and [BLine-Lib](https://github.com/edanliahovetsky/BLine-Lib).

### **What Changes in Your Code**

Levels 2 and 3 of this handbook use 2027 names. The challenges and Levels 4-6 were written for 2026. The ideas are the same in 2027, but some names are not. The importer in 2027 VS Code fixes many of these for you.

| 2026 | 2027 |
| :---- | :---- |
| Packages start with `edu.wpi.first` | Packages start with `org.wpilib` |
| `SmartDashboard` and `SendableChooser` | Telemetry and Tunables, with `Selectable` as the chooser |
| Shuffleboard | Removed. Use Elastic or AdvantageScope. |
| `robotInit()` | The `Robot()` constructor |
| `teleopInit()` and `teleopExit()` | `teleopStart()` and `teleopEnd()` |
| `motor.set(0.5)` | `motor.setThrottle(0.5)` |
| Test mode | Utility mode |
| `new TalonFX(5)` | `new TalonFX(5, new CANBus(CANPort.CAN_S2))` |
| Field origin at a corner of the field | Field origin at the **center**, with +X toward the blue alliance wall |

The new field origin affects every autonomous path and every pose from vision. Test imported autos slowly, with a hand on the disable key.

Read [New for 2027](https://docs.wpilib.org/en/latest/docs/yearly-overview/yearly-changelog.html) for the full list.

## **2026 Setup (roboRIO)**

Use this for 2026 Rebuilt, Baby Taz, and any other robot that still has a roboRIO. The 2027 versions do not work with a roboRIO.

| What | Why | Link |
| :---- | :---- | :---- |
| FRC Game Tools (2026) | Images the roboRIO and runs the NI Driver Station | [NI download](https://www.ni.com/en/support/downloads/drivers/download.frc-game-tools.html) |
| WPILib 2026.2.1 | Writes and deploys robot code | [WPILib 2026.2.1](https://github.com/wpilibsuite/allwpilib/releases/tag/v2026.2.1) |
| Phoenix Tuner X | Updates CTRE devices. Keep them on 2026 (`26.x`) firmware. | [Microsoft Store](https://apps.microsoft.com/detail/9nvv4pwdw27z) |
| Choreo 2026 | Edits the 2026 autonomous paths | [Choreo 2026.0.3](https://github.com/SleipnirGroup/Choreo/releases/tag/v2026.0.3) |

The vendor libraries for these robots are already saved in each project's `vendordeps` folder, so you do not have to add them again.

## **Setup Checklist**

- [ ] I know whether my robot uses Systemcore or a roboRIO
- [ ] Driver Station installed (FIRST for Systemcore, NI for roboRIO)
- [ ] WPILib installed for that robot's year
- [ ] Systemcore or roboRIO image matches WPILib
- [ ] Phoenix Tuner X installed and device firmware updated
- [ ] GitHub Desktop installed and signed in
- [ ] Choreo installed, if I work on autonomous
- [ ] The robot project builds without errors
- [ ] Driver Station connects to the practice robot

## **Tips for Rookies**

**Do this:**

- Check for updates every month during build season
- Test on a practice board before the robot when you can
- Read the whole error message. It usually names the file and line.

**Avoid this:**

- Skipping firmware updates, which causes strange bugs
- Installing old versions from saved bookmarks
- Updating anything the night before a competition
- Working directly on competition code without testing

!!! note "Coach"
    <!-- category: real-robot demo opportunity -->
    **Have each student set up a laptop from start to finish.** It takes a meeting, and it means more than one person can rebuild a laptop at an event. Freeze all versions about a week before competition, and write them down.

## **Programming Resources**

### **Our Code**

- [2026 Rebuilt](https://github.com/CyberCoyotes/2026-Rebuilt): the 2026 competition robot
- [Baby Taz](https://github.com/CyberCoyotes/2026-BabyTaz): the practice robot, where we test ideas. Not everything in it is finished or correct.

### **Official Documentation**

- [WPILib](https://docs.wpilib.org/en/latest/)
- [CTRE Phoenix 6](https://v6.docs.ctr-electronics.com/en/stable/)
- [Limelight](https://docs.limelightvision.io/)
- [Choreo](https://choreo.autos/)

### **Command-Based Programming and Motion Control**

- [Command-Based Programming (WPILib)](https://docs.wpilib.org/en/stable/docs/software/commandbased/index.html)
- [FRC 0 to Autonomous (video series)](https://www.youtube.com/watch?v=wW_djLkD1B8&list=PLmP1wEW3bIBK8TZmPT3gxzRv2V-S4Wrle)
- [Trapezoidal Motion Profiles (WPILib)](https://docs.wpilib.org/en/stable/docs/software/advanced-controls/controllers/trapezoidal-profiles.html)
- [PID Theory and Robotics Explained (video)](https://youtu.be/_bWvXn4ilrY)
- [AprilTag Introduction (WPILib)](https://docs.wpilib.org/en/stable/docs/software/vision-processing/apriltag/index.html)

### **Example Code**

- [WPILib example projects](https://docs.wpilib.org/en/stable/docs/software/examples-tutorials/wpilib-examples.html)
- [CTRE Phoenix 6 examples](https://github.com/CrossTheRoadElec/Phoenix6-Examples)

### **Community Help**

- [Chief Delphi programming forum](https://www.chiefdelphi.com/c/technical/programming/): look for the "Open Alliance" and "Everybot" threads each year
- [FRC Discord](https://discord.gg/frc)

AI assistants such as Claude and ChatGPT can help you research a problem or explain an error. Check what they tell you against the official documentation, especially for 2027, because much of what they learned describes older versions.
