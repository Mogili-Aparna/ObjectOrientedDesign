package org.ood.oop.interfaces;

/**
 * Interface defining the contract for all objects that can fly.
 * This separates the "can fly" behavior from the Animal class hierarchy.
 */
public interface Flyable {
    /**
     * Abstract method that must be implemented by any class that flies.
     */
    void fly();
}
