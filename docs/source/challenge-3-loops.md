# **Challenge 3: Loops**

**Goal:** Count how many shots a battery can power.  
**Time:** 60 to 90 minutes, no robot needed  
**Use:** [Level 1, For Loops](guide-to-java-level-1.md#for-loops) and [While Loops](guide-to-java-level-1.md#while-loops)  
**New words:** [loop](glossary.md#l), [for loop](glossary.md#f), [while loop](glossary.md#w), [increment](glossary.md#i)

## **Warm-up**

Without notes:

1. What does `&&` mean? What does `!` mean?
2. What is wrong here? `if (hasPiece = true)`
3. Write an `if` statement that prints `Low` when `batteryVolts` is below `11.0`.

## **1. Predict, Run, Change**

Type this into `Countdown.java`:

```java
public class Countdown {
    public static void main(String[] args) {
        for (int count = 3; count > 0; count--) {
            System.out.println("Count: " + count);
        }
        System.out.println("Go!");

        int pieces = 0;
        while (pieces < 3) {
            pieces = pieces + 1;
            System.out.println("Pieces: " + pieces);
        }
    }
}
```

**Predict:** Write every line it will print, in order.

**Run it,** then **change it** and predict each time:

1. Make the countdown start at 5.
2. Make it count up from 1 to 5 instead.
3. Swap the two lines inside the `while` loop. What changed, and why?

## **2. Word Hunt**

Open [`PhoenixUtil.java`, line 21](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/utilities/PhoenixUtil.java#L21-L28). This code sends settings to a motor. A device that is still starting up can miss them, so the code tries again.

- What is the most times it will try?
- Which part of line 22 is the increment?
- What makes it stop early?

## **3. Fix It**

This program has **two** mistakes, and neither gives an error message. One of them never stops. To stop a program, click in the terminal and press **Ctrl+C**.

```java
public class FixLoops {
    public static void main(String[] args) {
        // Should print Shot 1 through Shot 5
        for (int shot = 1; shot < 5; shot++) {
            System.out.println("Shot " + shot);
        }

        // Should print Cooling 3, Cooling 2, Cooling 1
        int secondsLeft = 3;
        while (secondsLeft > 0) {
            System.out.println("Cooling " + secondsLeft);
        }

        System.out.println("Done");
    }
}
```

When it works, it prints five shots, then `Cooling 3`, `Cooling 2`, `Cooling 1`, and `Done`.

## **4. Build It: Battery Drain**

Start an empty file named `BatteryDrain.java`.

- The battery starts at `12.5` volts.
- Every shot uses `0.25` volts.
- Keep shooting while the battery is at `11.0` volts or more.
- Print the shot number and the volts left after each shot.
- At the end, print how many shots you took.

These are example numbers. A real battery does not drain this evenly.

```text
Shot 1: 12.25 volts
Shot 2: 12.0 volts
Shot 3: 11.75 volts
Shot 4: 11.5 volts
Shot 5: 11.25 volts
Shot 6: 11.0 volts
Shot 7: 10.75 volts
Stopped after 7 shots
```

## **Done When**

- [ ] Your output matches the eight lines above.
- [ ] Starting at `12.0` volts gives 5 shots, and you changed only one line.
- [ ] You can explain why a `while` loop fits here better than a `for` loop.
- [ ] Your word log has four new words.

## **Stretch**

The hopper holds only 5 pieces. Make the loop stop when the battery is low **or** the hopper is empty, whichever happens first. Test it with a battery that starts at `12.5` and one that starts at `11.5`.

!!! warning "Robots already have a loop"
    WPILib runs your robot code over and over, 50 times every second. A `while` loop that waits for something would freeze the whole robot. On the robot, you will use an `if` or a command instead.

??? note "Coach: answers"
    <!-- category: let them fail here -->
    **Fix it:** the `for` loop needs `shot <= 5`, and the `while` loop needs `secondsLeft = secondsLeft - 1;` inside it. Let the program run away. Stopping one with Ctrl+C takes away the fear of it.

    **Expect the question** about why shot 7 happens at 11.0 volts. The rule says 11.0 or more, so the sixth shot leaves enough for one more. Ask what would change with `>`.

    **Stretch:** use `&&` in the condition: `batteryVolts >= 11.0 && shots < 5`. Starting at 12.5 gives 5 shots and starting at 11.5 gives 3. Many students try `||` first because the instructions say "or."

    **Finished program:** [`BatteryDrain.java`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/challenges/challenge-3)

**Next:** [Challenge 4: Methods](challenge-4-methods.md)
