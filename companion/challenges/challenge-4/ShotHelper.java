// Challenge 4 answer. Try the challenge first: docs/source/challenge-4-methods.md

public class ShotHelper {
    public static void main(String[] args) {
        System.out.println("12.4 volts, piece: " + canShoot(12.4, true));
        System.out.println("12.4 volts, no piece: " + canShoot(12.4, false));
        System.out.println("10.5 volts, piece: " + canShoot(10.5, true));
        System.out.println("11.0 volts, piece: " + canShoot(11.0, true));
    }

    public static boolean isBatteryReady(double volts) {
        return volts >= 11.0;  // example number, not a tuned value
    }

    public static boolean canShoot(double volts, boolean hasPiece) {
        return hasPiece && isBatteryReady(volts);
    }
}
