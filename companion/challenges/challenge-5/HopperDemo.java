// Tests the Hopper class from Challenge 5: docs/source/challenge-5-classes.md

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
