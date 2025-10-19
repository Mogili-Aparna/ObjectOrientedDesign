package org.ood.oop.forest;
/**
 * The main class representing a Forest habitat to instantiate and test the Animal objects.
 */
public class Forest {

    /**
     * Runs the Forest simulation by instantiating various animals and calling their methods.
     */
    public void startSimulation() {
        IO.println("===========================================");
        IO.println("🌳🌲🌲🌳FOREST HABITAT SIMULATION 🌳🌲🌲🌳");
        IO.println("===========================================");

        // 1. Instantiate three generic Animals found in a forest
        IO.println("\n--- Testing Generic Forest Animals (Bear, Deer, Snake) ---");

        // Animal 1: Bear (A large forest mammal)
        // Note: Still uses the base Animal class for simplicity
        Animal bear = new Animal(8, "Male", 650.0, "Bruno the Bear");
        IO.println("Created: " + bear.getName());
        bear.eat();
        bear.sleep();

        // Animal 2: Deer (A common herbivore)
        Animal deer = new Animal(4, "Female", 150.0, "Daphne the Deer");
        IO.println("Created: " + deer.getName());
        deer.sleep();

        // Animal 3: Wolf (A predator)
        Animal wolf = new Animal(6, "Male", 95.0, "Winston the Wolf");
        IO.println("Created: " + wolf.getName());
        wolf.eat();


        // 2. Instantiate and test the subclasses relevant to a forest ecosystem
        IO.println("\n--- Testing Subclasses (Bird and Fish) ---");

        // --- Non-Flying Birds (Chicken and Peacock) ---
        IO.println("\n--- Non-Flying Birds (Bird extends Animal) ---");
        Chicken hen = new Chicken(2, "Female", 5.0);
        hen.peck();
        hen.flyShortDistance(); // Unique behavior
        hen.layEgg();           // Inherited from Bird

        Peacock peacock = new Peacock(5, "Male", 15.0);
        peacock.displayFeathers(); // Unique behavior
        peacock.eat();             // Inherited from Animal

        // --- Flying Birds (AirborneBird implements Flyable) ---
        IO.println("\n--- Flying Birds (AirborneBird extends Bird) ---");
        Sparrow sparrow = new Sparrow(1, "Female", 0.1);
        sparrow.fly();

        // Instantiate a Bird: A eagle
        Eagle eagle = new Eagle(4, "Male", 8.0);
        IO.println("Created: " + eagle.getName()); // Output: Male Bird
        eagle.eat();     // Inherited from Animal
        eagle.fly();     // from flyable interface
        eagle.sleep();   // Inherited from Animal

        IO.println();

        // Instantiate a Fish: A Salmon (for a forest river)
        // Still uses the Fish subclass
        Fish salmon = new Fish(1, "Female", 8.0);
        IO.println("Created: " + salmon.getName()); // Output: Female Fish
        salmon.sleep();    // Inherited from Animal
        salmon.swim();     // Unique to Fish
        salmon.eat();      // Inherited from Animal

        IO.println("\n===========================================");
        IO.println("🌳🌲🌲🌳FOREST SIMULATION COMPLETE 🌳🌲🌲🌳");
        IO.println("===========================================");
    }
}