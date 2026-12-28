// Challenge 1 answer. Try the challenge first: docs/source/challenge-1-variables.md

public class PitReport {
    public static void main(String[] args) {
        String robotName = "Baby Taz";
        int matchNumber = 12;
        double startVolts = 12.5;
        double endVolts = 11.75;
        boolean isBumperSecure = true;

        // Store the answer in a variable so its name explains the math
        double voltsUsed = startVolts - endVolts;

        System.out.println("Robot: " + robotName);
        System.out.println("Match: " + matchNumber);
        System.out.println("Volts used: " + voltsUsed);
        System.out.println("Bumpers secure: " + isBumperSecure);
    }
}
