package org.ood.oop.forest;

import org.ood.oop.interfaces.Swimmable;

/**
 * A subclass representing a Fish, which inherits from Animal.
 */
class Fish extends Animal implements Swimmable {

    /**
     * Constructor for the Fish class.
     */
    public Fish(int age, String gender, double weightInPounds) {
        // Call the parent class (Animal) constructor
        super(age, gender, weightInPounds, gender + " Fish");
    }

    /**
     * Implements the unique swimming behavior for a Fish from the Swimmable interface.
     */
    @Override
    public void swim() {
        IO.println("🐠 " + getName() + " is gracefully swimming underwater.");
    }
}
