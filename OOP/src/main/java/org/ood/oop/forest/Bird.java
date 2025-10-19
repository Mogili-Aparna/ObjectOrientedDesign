package org.ood.oop.forest;

/**
 * An abstract class representing common features of birds.
 * Extends Animal, but DOES NOT implement Flyable (to allow non-flying birds).
 */
public abstract class Bird extends Animal {

    public Bird(int age, String gender, double weightInPounds, String name) {
        super(age, gender, weightInPounds, name);
    }

    /**
     * Unique bird behavior: laying eggs.
     */
    public void layEgg() {
        IO.println("🥚 " + getName() + " is laying an egg.");
    }
}
