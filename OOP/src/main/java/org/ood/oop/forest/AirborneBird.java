package org.ood.oop.forest;

import org.ood.oop.interfaces.Flyable;

/**
 * Intermediate abstract class for birds that are capable of flight.
 * This class inherits from Bird and explicitly implements the Flyable contract,
 * forcing all flying subclasses (Eagle, Sparrow) to define their fly() method.
 */
public abstract class AirborneBird extends Bird implements Flyable {

    public AirborneBird(int age, String gender, double weightInPounds, String name) {
        super(age, gender, weightInPounds, name);
    }

    // Subclasses must implement fly().
}

