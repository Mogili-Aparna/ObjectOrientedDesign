package org.ood.oop;

import org.ood.oop.forest.Forest;

/**
 * The main simulation class for the overall OOD project.
 * This class orchestrates the Human simulation and the Forest simulation.
 */
public class Earth {

    /**
     * The standard Java entry point for program execution.
     */
     static void main() {
         IO.println("==========================================");
         IO.println("🌎 Earth Simulation Starting (Orchestrator) 🌎");
         IO.println("==========================================");
         // --- PART 1: HUMAN SIMULATION ---
         runHumanSimulation();
         // ---------------------------------
         IO.println();
         // --- PART 2: FOREST SIMULATION (Calling Forest methods from Earth) ---
         IO.println("\n--- Starting Forest Simulation ---");

         // 1. Instantiate the Forest object
         Forest ecosystem = new Forest();

         // 2. Call the simulation method on the instance
         ecosystem.startSimulation();
         // ---------------------------------------------------------------------
         IO.println("\n==========================================");
         IO.println("Simulation complete. All systems tested.");
         IO.println("==========================================");
         IO.println();
         IO.println("==========================================");
         IO.println("🌎 Earth Simulation Completed 🌎");
         IO.println("==========================================");
     }
    /**
     * Instantiates and tests the Human objects. This method isolates the
     * Human-related logic for better modularity.
     */
    private static void runHumanSimulation() {
        // 1. Instantiate using the default (no-argument) constructor
        // Fields must be set manually after creation
        Human anirudh = new Human();
        anirudh.setName("Mogili Anirudh Reddy");
        anirudh.setAge(21);
        anirudh.eyeColor = "Black";
        anirudh.heightInInches = 66;

        // Calling methods on the manually configured object
        anirudh.speak();
        anirudh.eat();
        IO.println();

        // 2. Instantiate four objects using the parameterized constructor
        // All fields are initialized in a single step
        Human yogi = new Human("Jaya Yogeshwar Reddy", 16, "Brown", 57);
        Human anusha = new Human("Mogili Anusha", 28, "Blue", 60);
        Human anitha = new Human("Mogili Anitha", 29, "Green", 55);

        // Calling the primary behavior (speak) on the parameterized objects
        yogi.speak();
        anusha.speak();
        anitha.speak();

        IO.println("----------------------------------------");
        IO.println("Simulation complete. All humans introduced.");

         Forest ecosystem = new Forest();
         ecosystem.startSimulation();
    }
}
