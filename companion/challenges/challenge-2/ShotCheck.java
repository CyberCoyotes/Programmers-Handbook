// Challenge 2 answer. Try the challenge first: docs/source/challenge-2-decisions.md

public class ShotCheck {
    public static void main(String[] args) {
        double minimumVolts = 11.0;  // example number, not a tuned value

        double batteryVolts = 12.4;
        boolean hasPiece = true;

        // Check for a piece first: without one, the battery does not matter
        if (!hasPiece) {
            System.out.println("WAIT: no piece");
        } else if (batteryVolts < minimumVolts) {
            System.out.println("WAIT: low battery");
        } else {
            System.out.println("SHOOT");
        }
    }
}
