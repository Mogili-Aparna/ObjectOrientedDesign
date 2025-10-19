package org.ood.oop.forest;

/**
 * A concrete class representing an Eagle, extends the AirborneBird abstract class.
 */
public class Eagle extends AirborneBird {

    public Eagle(int age, String gender, double weightInPounds) {
        super(age, gender, weightInPounds, gender + " Eagle");
    }

    /**
     * Implements the flying behavior specific to a large eagle.
     */
    @Override
    public void fly() {
        IO.println("🦅 " + getName() + " is circling high, looking for prey.");
    }
}
