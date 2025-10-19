package org.ood.oop;

import org.ood.oop.forest.Animal;

/**
 * Represents a Human being with basic characteristics and behaviors.
 * This class demonstrates instance fields and constructors in Java.
 */
public class Human extends Animal {
    // Instance Fields (Characteristics)
    String eyeColor;
    int heightInInches;

    /**
     * Default constructor. Creates a Human object with default (empty) values.
     */
    public Human() {
        super(0, "Unknown", 0.0, "Unnamed Human");
        // Initializes fields to default values (null for String, 0 for int)
    }

    /**
     * Parameterized constructor. Creates a Human object with specified values.
     * @param name The full name of the human.
     * @param age The age in years.
     * @param eyeColor The color of the eyes.
     * @param heightInInches The height measured in inches.
     */
    public Human(String name, int age, String eyeColor, int heightInInches) {
        // Simple weight calculation placeholder
        super(age, "Various", (heightInInches * heightInInches) * 0.3, name);
        this.eyeColor = eyeColor;
        this.heightInInches = heightInInches;
    }

    // Behaviors (Methods)

    /**
     * Prints a self-introduction containing all the human's characteristics.
     * Uses IO.println for standard output.
     */
    public void speak() {
        IO.println("--- Introduction ---");
        IO.println("Hello, I am " + getName() + ".");
        IO.println("I am " + heightInInches + " inches tall.");
        IO.println("I am " + getAge() + " years old.");
        IO.println("My eyes are " + eyeColor + " in color.");
        IO.println("--------------------");
    }

    /**
     * Simulates the human walking.
     */
    public void walk() {
        IO.println("🚶  "+getName() + " is walking...");
    }

    /**
     * Simulates the human eating.
     */
    public void eat() {
        IO.println("🍽️ " +getName() + " is eating a meal.");
    }

    /**
     * Simulates the human working.
     */
    public void work() {
        IO.println("💻 "+getName() + " is working hard.");
    }
}
