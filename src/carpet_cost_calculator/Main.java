package carpet_cost_calculator;

/**
 * Write a class with the name Main. The class needs to have a main method.
 */
// Main class to test the Carpet Cost Calculator program
public class Main {

    public static void main(String[] args) {
        // Create a Carpet object with cost 3.5 per square meter
        Carpet carpet = new Carpet(3.5);

        // Create a Floor object with width 2.75 meters and length 4.0 meters
        Floor floor = new Floor(2.75, 4.0);

        // Create a Calculator object with the floor and carpet objects
        Calculator calculator = new Calculator(floor, carpet);

        // Calculate and print the total cost for this floor and carpet
        System.out.println("total= " + calculator.getTotalCost());

        // Create another Carpet object with cost 1.5 per square meter
        carpet = new Carpet(1.5);

        // Create another Floor object with width 5.4 meters and length 4.5 meters
        floor = new Floor(5.4, 4.5);

        // Update the Calculator object with the new floor and carpet
        calculator = new Calculator(floor, carpet);

        // Calculate and print the total cost for the new floor and carpet
        System.out.println("total= " + calculator.getTotalCost());
    }
}
