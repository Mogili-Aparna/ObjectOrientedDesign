package org.ood.oop.forest;
/**
 * The base class representing a generic Animal.
 * Holds all common state (fields) and common behaviors (eat, sleep).
 */
public class Animal {
    // Common Fields (Instance Variables)
    private int age;
    private String gender;
    private double weightInPounds;
    private String name; // Added for better identification in output

    /**
     * Constructor for the Animal class.
     */
    public Animal(int age, String gender, double weightInPounds, String name) {
        this.age = age;
        this.gender = gender;
        this.weightInPounds = weightInPounds;
        this.name = name;
    }

    // Common Behaviors (Methods)

    /**
     * Defines the eating behavior.
     */
    public void eat() {
        IO.println("🍽️ " + name + " (Age: " + age + ") is eating a standard meal.");
    }

    /**
     * Defines the sleeping behavior.
     */
    public void sleep() {
        IO.println("😴 " + name + " is sleeping peacefully.");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getWeightInPounds() {
        return weightInPounds;
    }

    public void setWeightInPounds(double weightInPounds) {
        this.weightInPounds = weightInPounds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}