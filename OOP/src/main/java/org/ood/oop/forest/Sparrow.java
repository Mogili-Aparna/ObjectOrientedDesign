package org.ood.oop.forest;

/**
 * A concrete class representing a Sparrow, extends the AirborneBird abstract class.
 */
public class Sparrow extends AirborneBird {

    public Sparrow(int age, String gender, double weightInPounds) {
        super(age, gender, weightInPounds, gender + " Sparrow");
    }

    /**
     * Implements the flying behavior specific to a small sparrow.
     */
    @Override
    public void fly() {
        IO.println("🐦 " + getName() + " is flitting between branches.");
    }
}
