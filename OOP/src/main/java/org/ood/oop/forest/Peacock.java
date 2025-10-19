package org.ood.oop.forest;

/**
 * A concrete class representing a Peacock. Extends Bird but NOT AirborneBird.
 */
public class Peacock extends Bird {

    public Peacock(int age, String gender, double weightInPounds) {
        super(age, gender, weightInPounds, gender + " Peacock");
    }

    // Unique Peacock Behavior
    public void displayFeathers() {
        IO.println("🦚 " + getName() + " is proudly displaying its tail feathers.");
    }
}
