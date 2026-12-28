// Challenge 5 answer. Try the challenge first: docs/source/challenge-5-classes.md

public class Hopper {
    private int fuelCount;
    private int capacity;

    public Hopper(int maxFuel) {
        capacity = maxFuel;
        fuelCount = 0;
    }

    // The hopper protects its own count: it can never go above capacity...
    public void addFuel() {
        if (!isFull()) {
            fuelCount = fuelCount + 1;
        }
    }

    // ...or below zero
    public void shootFuel() {
        if (hasFuel()) {
            fuelCount = fuelCount - 1;
        }
    }

    public boolean hasFuel() {
        return fuelCount > 0;
    }

    public boolean isFull() {
        return fuelCount >= capacity;
    }

    public int getFuelCount() {
        return fuelCount;
    }
}
