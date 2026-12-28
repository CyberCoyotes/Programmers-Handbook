# **Challenge 2: Decisions**

**Goal:** Decide whether the robot is allowed to shoot.  
**Time:** 60 to 90 minutes, no robot needed  
**Use:** [Level 1, If/Else Statements](guide-to-java-level-1.md#ifelse-statements) and the [Syntax Sheet](java-syntax-sheet.md)  
**New words:** [condition](glossary.md#c), [if/else](glossary.md#i), [comparison operator](glossary.md#c), [logical operator](glossary.md#l)

## **Warm-up**

Without notes:

1. Which data type stores `12.4`? Which stores `true`?
2. Write a line that makes a variable for your age.
3. What is missing? `int teamNumber = 3603`

## **1. Predict, Run, Change**

Type this into `BatteryStatus.java`:

```java
public class BatteryStatus {
    public static void main(String[] args) {
        double batteryVolts = 11.6;

        if (batteryVolts >= 12.5) {
            System.out.println("Battery is fresh");
        } else if (batteryVolts >= 11.5) {
            System.out.println("Battery is OK");
        } else {
            System.out.println("Change the battery");
        }

        boolean hasPiece = true;
        boolean isAimed = false;

        if (hasPiece && isAimed) {
            System.out.println("Ready to shoot");
        } else {
            System.out.println("Not ready");
        }
    }
}
```

**Predict:** Which two lines will it print?

**Run it,** then **change it** and predict each time:

1. Set `batteryVolts` to `12.5`, then `11.5`, then `11.4`.
2. Change `&&` to `||`. What does each one mean in plain English?
3. Put `!` in front of `isAimed`. What did it do?

## **2. Word Hunt**

Open [`IndexerSubsystem.java`, line 86](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/indexer/IndexerSubsystem.java#L86-L99). This code uses a sensor to notice a piece of FUEL.

- Find two conditions.
- Line 87 stores the answer to a comparison in a variable. What data type is `isFuelDetected`?
- Now look at [line 188](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/indexer/IndexerSubsystem.java#L188-L192). Read the three conditions aloud, saying "and" and "not" for the symbols.

## **3. Fix It**

This program has **three** mistakes. Only one gives an error message. The other two run and give the wrong answer, which is what makes them sneaky.

```java
public class FixShotCheck {
    public static void main(String[] args) {
        double batteryVolts = 10.0;
        boolean hasPiece = false;

        if (hasPiece = true) {
            System.out.println("Has a piece");
        } else {
            System.out.println("No piece");
        }

        if (batteryVolts > 11.0); {
            System.out.println("Battery is OK");
        }

        if (batteryVolts => 12.5) {
            System.out.println("Battery is fresh");
        }
    }
}
```

The battery is low and there is no piece, so the fixed program prints one line:

```text
No piece
```

## **4. Build It: Shot Checker**

Start an empty file named `ShotCheck.java`. Make a `double` for the battery volts and a `boolean` for `hasPiece`. Print one message that follows these rules:

- No piece: `WAIT: no piece`
- Has a piece, but the battery is below 11.0 volts: `WAIT: low battery`
- Otherwise: `SHOOT`

The 11.0 is an example number. On a real robot you would test to find it.

## **Done When**

- [ ] Your program gives the right answer for all five rows:

    | `batteryVolts` | `hasPiece` | Prints |
    | :---- | :---- | :---- |
    | `12.4` | `true` | `SHOOT` |
    | `12.4` | `false` | `WAIT: no piece` |
    | `10.5` | `true` | `WAIT: low battery` |
    | `10.5` | `false` | `WAIT: no piece` |
    | `11.0` | `true` | `SHOOT` |

- [ ] You can explain the difference between `=` and `==`.
- [ ] Your word log has four new words.

## **Stretch**

Add a `boolean` named `isAimed` and a new message, `WAIT: not aimed`. Decide where it belongs in the order. How many rows does your test table need now?

??? note "Coach: answers"
    <!-- category: common student misconception -->
    **Fix it:** `=>` should be `>=`. `hasPiece = true` assigns instead of comparing, so use `hasPiece == true` or, better, `if (hasPiece)`. The semicolon after `(batteryVolts > 11.0)` ends the `if` early, so the block below it always runs.

    **Let them stall on the silent two.** After the error message is gone, the program prints two wrong lines. Ask, "What did you expect, and which line printed that?" That question is how we debug a robot.

    **Finished program:** [`ShotCheck.java`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/challenges/challenge-2)

**Next:** [Challenge 3: Loops](challenge-3-loops.md)
