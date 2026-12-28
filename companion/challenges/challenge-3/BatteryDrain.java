// Challenge 3 answer. Try the challenge first: docs/source/challenge-3-loops.md

public class BatteryDrain {
    public static void main(String[] args) {
        double minimumVolts = 11.0;  // example numbers, not measured on a robot
        double voltsPerShot = 0.25;

        double batteryVolts = 12.5;
        int shots = 0;

        // A while loop fits because we do not know the number of shots ahead of time
        while (batteryVolts >= minimumVolts) {
            shots = shots + 1;
            batteryVolts = batteryVolts - voltsPerShot;
            System.out.println("Shot " + shots + ": " + batteryVolts + " volts");
        }

        System.out.println("Stopped after " + shots + " shots");
    }
}
