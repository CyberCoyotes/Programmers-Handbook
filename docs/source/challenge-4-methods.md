# **Challenge 4: Methods**

**Goal:** Turn your shot checker into a helper that other code can use.  
**Time:** 60 to 90 minutes, no robot needed  
**Use:** [Level 1, Part 3](guide-to-java-level-1.md#part-3-methods) and the [Syntax Sheet](java-syntax-sheet.md)  
**New words:** [method](glossary.md#m), [parameter](glossary.md#p), [argument](glossary.md#a), [return](glossary.md#r), [void](glossary.md#v)

## **Warm-up**

Without notes:

1. What does `count++` do?
2. How many times does this repeat? `for (int i = 0; i < 4; i++)`
3. Write a condition that is true when `hasPiece` is true and `batteryVolts` is at least `11.0`.

## **1. Predict, Run, Change**

Type this into `ScoreHelper.java`:

```java
public class ScoreHelper {
    public static void main(String[] args) {
        int total = addPoints(5, 3);
        announce("Baby Taz", total);
        System.out.println("Big score: " + isBigScore(total));
    }

    public static int addPoints(int autoPoints, int teleopPoints) {
        return autoPoints + teleopPoints;
    }

    public static void announce(String robotName, int points) {
        System.out.println(robotName + " scored " + points);
    }

    public static boolean isBigScore(int points) {
        return points >= 10;
    }
}
```

**Predict:** What will it print? In what order do the methods run?

**Run it,** then **change it** and predict each time:

1. Change the `5` to `9`.
2. Call `announce` a second time with a different robot name.
3. Write a new method, `doublePoints`, that takes an `int` and returns twice as much. Print its answer.

The word in front of the method name is what it gives back: `int`, `boolean`, or `void` for nothing. The word `static` lets `main` call these methods directly. You will drop it in Challenge 5.

## **2. Word Hunt**

Open [`IntakeSubsystem.java`, line 92](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/intake/IntakeSubsystem.java#L92-L94), then look at [lines 165 to 173](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/intake/IntakeSubsystem.java#L165-L173).

- Which method returns a value? Which ones are `void`?
- Which name asks a question? Which names give an order?
- Find a line that calls a method and passes it an argument.

## **3. Fix It**

This program has **three** mistakes:

```java
public class FixHelpers {
    public static void main(String[] args) {
        System.out.println("Ready: " + isBatteryReady("12.4"));
        System.out.println("Points: " + doublePoints(4));
    }

    public static boolean isBatteryReady(double volts) {
        volts >= 11.0;
    }

    public static void doublePoints(int points) {
        return points * 2;
    }
}
```

When it works, it prints:

```text
Ready: true
Points: 8
```

## **4. Build It: Shot Helper**

Start an empty file named `ShotHelper.java`. Write two methods:

- `isBatteryReady` takes the volts and returns `true` at 11.0 or more.
- `canShoot` takes the volts and `hasPiece`. It returns `true` only when the robot has a piece **and** the battery is ready. It should call `isBatteryReady` instead of repeating the comparison.

In `main`, call `canShoot` four times to test it:

```text
12.4 volts, piece: true
12.4 volts, no piece: false
10.5 volts, piece: false
11.0 volts, piece: true
```

## **Done When**

- [ ] Your output matches the four lines above.
- [ ] The number `11.0` appears only once in your rules. (The test in `main` does not count.)
- [ ] You can point to a parameter and an argument in your code and say how they differ.
- [ ] Your word log has five new words.

## **Stretch**

Write `shotMessage`, which takes the same two parameters and returns a `String`: `SHOOT`, `WAIT: no piece`, or `WAIT: low battery`. Compare it with your Challenge 2 program. Which one would you rather put on a robot with three buttons that can shoot?

??? note "Coach: answers"
    <!-- category: common student misconception -->
    **Fix it:** `"12.4"` is text, so remove the quotes. `isBatteryReady` needs `return` before the comparison. `doublePoints` returns a number, so `void` should be `int`.

    **Printing is not returning.** Many students write a method that prints `true` and think it returned `true`. Ask them to use the answer in an `if`. Only a returned value works there.

    Names like `canShoot()` and `hasPiece()` are the helper methods our robot code is built from. When a student asks for a bigger pattern, stay with these until several booleans start to disagree with each other.

    **Finished program:** [`ShotHelper.java`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/challenges/challenge-4)

**Next:** [Challenge 5: Classes](challenge-5-classes.md)
