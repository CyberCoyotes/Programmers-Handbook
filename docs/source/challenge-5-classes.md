# **Challenge 5: Classes**

**Goal:** Build a hopper that keeps track of its own FUEL.  
**Time:** 75 to 90 minutes, no robot needed  
**Use:** [Level 1: Classes and Objects](guide-to-java-level-1.md#classes-and-objects) and the [Syntax Sheet](java-syntax-sheet.md)  
**New words:** [class](glossary.md#c), [object](glossary.md#o), [field](glossary.md#f), [constructor](glossary.md#c), [private](glossary.md#p)

## **Warm-up**

Without notes:

1. What does `void` mean?
2. In `canShoot(12.4, true)`, what do we call `12.4`?
3. Write a method named `isEmpty` that takes an `int` and returns `true` when it is `0`.

## **1. Predict, Run, Change**

This program uses two files in the same folder. The first is `Battery.java`:

```java
public class Battery {
    private String label;
    private double volts;

    public Battery(String batteryLabel, double startingVolts) {
        label = batteryLabel;
        volts = startingVolts;
    }

    public void drain(double amount) {
        volts = volts - amount;
    }

    public boolean isReady() {
        return volts >= 11.0;
    }

    public void printStatus() {
        System.out.println(label + ": " + volts + " volts, ready: " + isReady());
    }
}
```

The second is `BatteryDemo.java`. Run this one, because it has `main`:

```java
public class BatteryDemo {
    public static void main(String[] args) {
        Battery red = new Battery("Red", 12.5);
        Battery blue = new Battery("Blue", 12.0);

        red.drain(1.75);

        red.printStatus();
        blue.printStatus();
    }
}
```

**Predict:** Does draining the red battery change the blue one?

**Run it,** then **change it** and predict each time:

1. Drain the blue battery by `0.5`.
2. Make a third battery.
3. Add a `charge` method to `Battery` that does the opposite of `drain`, and use it.

Notice that the methods in `Battery` have no `static`. They belong to one battery at a time.

## **2. Word Hunt**

Open [`IndexerSubsystem.java`, line 45](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/indexer/IndexerSubsystem.java#L45-L52).

- Find three fields. Are they `public` or `private`?
- Scroll down to [line 66](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/indexer/IndexerSubsystem.java#L63-L75). How can you tell this is a constructor and not a method?
- Look at [line 173](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/subsystems/indexer/IndexerSubsystem.java#L173-L175). How does other code find out whether FUEL is detected if the field is `private`?
- In [`RobotContainer.java`, line 64](https://github.com/CyberCoyotes/2026-Rebuilt/blob/6db241447465b3dc55f5f4368c895d865537d7c0/src/main/java/frc/robot/RobotContainer.java#L64-L65), one class makes two objects. What are they for?

## **3. Fix It**

These two files have **four** mistakes. Three give error messages. The fourth lets the program run but gives the wrong answer.

```java
public class Claw {
    private boolean isOpen;

    public claw(boolean startsOpen) {
        isOpen = startsOpen;
    }

    public void close() {
        boolean isOpen = false;
    }

    public boolean isOpen() {
        return isOpen;
    }
}
```

```java
public class ClawDemo {
    public static void main(String[] args) {
        Claw claw = Claw(true);
        System.out.println("Open: " + claw.isOpen());

        claw.isOpen = false;
        System.out.println("Open: " + claw.isOpen());
    }
}
```

When it works, it prints:

```text
Open: true
Open: false
```

Keep `isOpen` private. The claw already has a method for the job.

## **4. Build It: Hopper**

Write `Hopper.java` from an empty file. A hopper has a `fuelCount` and a `capacity`, both `private`. The constructor sets the capacity, and the count starts at zero. It needs these methods:

| Method | What it does |
| :---- | :---- |
| `addFuel()` | Adds one, unless the hopper is full |
| `shootFuel()` | Removes one, unless the hopper is empty |
| `hasFuel()` | Returns `true` when there is at least one |
| `isFull()` | Returns `true` when the count has reached the capacity |
| `getFuelCount()` | Returns the count |

Test it with this `HopperDemo.java`:

```java
public class HopperDemo {
    public static void main(String[] args) {
        Hopper hopper = new Hopper(3);

        hopper.shootFuel();  // nothing to shoot yet
        System.out.println("Count: " + hopper.getFuelCount());
        System.out.println("Has fuel: " + hopper.hasFuel());

        for (int i = 0; i < 5; i++) {
            hopper.addFuel();
        }
        System.out.println("Count: " + hopper.getFuelCount());
        System.out.println("Full: " + hopper.isFull());

        hopper.shootFuel();
        System.out.println("Count: " + hopper.getFuelCount());
        System.out.println("Full: " + hopper.isFull());
    }
}
```

```text
Count: 0
Has fuel: false
Count: 3
Full: true
Count: 2
Full: false
```

## **Done When**

- [ ] Your output matches the six lines above, without changing `HopperDemo`.
- [ ] No code outside `Hopper` can set the count to 100.
- [ ] You can explain the difference between a class and an object using your hopper.
- [ ] Your word log has five new words.

## **Stretch**

Use `Battery` and `Hopper` together. In a new `RobotDemo.java`, shoot one piece at a time and drain the battery by `0.25` each time, until the hopper is empty or the battery is not ready. Print which one ran out.

??? note "Coach: answers"
    <!-- category: common student misconception -->
    **Fix it:** the constructor must be `Claw`, with a capital C. `Claw(true)` needs `new` in front. `claw.isOpen = false` touches a private field, so call `claw.close()`. Then the second line still says `true`: writing `boolean` inside `close()` makes a new variable instead of changing the field. Remove the word `boolean` there.

    That last mistake never gives an error, so give students time to find it.

    **Point at the real robot.** One hopper on the robot, one `Hopper` object in the code. A subsystem is a class that owns its hardware the way `Hopper` owns its count.

    **Finished program:** [`Hopper.java` and `HopperDemo.java`](https://github.com/CyberCoyotes/Programmers-Handbook/tree/main/companion/challenges/challenge-5)

**Next:** [Challenge 6: First Motor](challenge-6-first-motor.md)
