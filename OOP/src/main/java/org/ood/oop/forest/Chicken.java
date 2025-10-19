package org.ood.oop.forest;

/**
 * A concrete class representing a Chicken. Extends Bird but NOT AirborneBird.
 */
public class Chicken extends Bird {

    public Chicken(int age, String gender, double weightInPounds) {
        super(age, gender, weightInPounds, gender + " Chicken");
    }

    // Unique Chicken Behavior
    public void peck() {
        IO.println("🐔 " + getName() + " is pecking at the ground.");
    }

    public void flyShortDistance() {
        IO.println("💨 " + getName() + " attempts a very short, awkward flight.");
    }
}
