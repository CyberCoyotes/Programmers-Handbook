# **Challenge 1: Variables**

**Goal:** Store facts about a robot and print a pit report.  
**Time:** 60 to 90 minutes, no robot needed  
**Use:** [Level 1: Basic Syntax](guide-to-java-level-1.md#basic-syntax) and the [Syntax Sheet](java-syntax-sheet.md)  
**New words:** [variable](glossary.md#v), [data type](glossary.md#d), [String](glossary.md#s), [boolean](glossary.md#b), [assignment](glossary.md#a)

First time here? Do the [laptop setup](challenges.md#set-up-your-laptop-once) first. There is no warm-up today.

## **1. Predict, Run, Change**

Type this into `BatteryReport.java`. Every program in these challenges starts with the same two lines. You will learn what they mean in Challenges 4 and 5.

```java
public class BatteryReport {
    public static void main(String[] args) {
        int teamNumber = 3603;
        double batteryVolts = 12.6;
        boolean hasPiece = false;
        String robotName = "Baby Taz";

        System.out.println("Robot: " + robotName);
        System.out.println("Team: " + teamNumber);
        System.out.println("Battery: " + batteryVolts + " volts");

        batteryVolts = 11.9;
        System.out.println("Battery: " + batteryVolts + " volts");
        System.out.println("Has piece: " + hasPiece);
    }
}
```

**Predict:** How many lines will it print? What will the two battery lines say?

**Run it.** Were you right?

**Change it,** one step at a time, and predict before each run:

1. Change the robot name.
2. Change `hasPiece` to `true`.
3. Add an `int` variable named `matchNumber` and print it.

## **2. Word Hunt**

Open the intake numbers in our robot code: [`Constants.java`, line 140](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/Constants.java#L140-L142).

- What data type are these three numbers? Why not `int`?
- What does the minus sign on the third one do to the rollers?
- Scroll up to [line 84](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/Constants.java#L84-L85). Why is a motor ID an `int`?

Words like `public static final` mean the value is a constant that never changes. You can ignore them for now.

## **3. Fix It**

This program has **four** mistakes. Type it into `FixBattery.java` exactly as shown, then use the error messages to fix it.

```java
public class FixBattery {
    public static void main(String[] args) {
        int batteryVolts = 12.4;
        string robotName = "Baby Taz";
        boolean hasPiece = "false";

        System.out.println("Robot: " + robotName)
        System.out.println("Battery: " + batteryVolts);
        System.out.println("Has piece: " + hasPiece);
    }
}
```

When it works, it prints:

```text
Robot: Baby Taz
Battery: 12.4
Has piece: false
```

## **4. Build It: Pit Report**

Start an empty file named `PitReport.java`. Make variables for:

- the robot's name
- the match number, `12`
- the battery volts at the start, `12.5`, and at the end, `11.75`
- whether the bumpers are secure

Then make one more variable, `voltsUsed`, and let Java calculate it.

```text
Robot: Baby Taz
Match: 12
Volts used: 0.75
Bumpers secure: true
```

## **Done When**

- [ ] Your program prints the four lines above.
- [ ] Changing `endVolts` to `11.5` makes it print `Volts used: 1.0`, and you changed only one line.
- [ ] You can tell a teammate when to use `int`, `double`, `boolean`, and `String`.
- [ ] Your word log has five new words.

## **Stretch**

The robot won 5 of 8 matches. Store both numbers as `int` and print `matchesWon / matchesPlayed`. Predict first. Why is the answer wrong, and how can you fix it? The coach note in [Level 1: Operators](guide-to-java-level-1.md#operators) can help.

??? note "Coach: answers"
    <!-- category: common student misconception -->
    **Fix it:** `12.4` needs `double`, `string` needs a capital S, `"false"` is text so the quotes must go, and the first `println` is missing its semicolon.

    **Watch for** students who read `=` as "equals." Have them say "gets" instead: "`batteryVolts` gets 11.9." That habit makes `==` much easier in Challenge 2.

    **Stretch:** two `int` values give `0`. Making either one a `double` gives `0.625`.

    **Finished program:** [`PitReport.java`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/challenges/challenge-1)

**Next:** [Challenge 2: Decisions](challenge-2-decisions.md)
