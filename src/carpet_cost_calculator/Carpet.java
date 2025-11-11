package carpet_cost_calculator;

/**
 * Write a class with the name Carpet. The class needs one field (instance variable) with name cost of type double.
 * The class needs to have one constructor with parameter cost of type double and it needs to initialize the field.
 * In case the cost parameter is less than 0 it needs to set the cost field value to 0. Write the following methods (instance methods):
 * Method named getCost without any parameters, it needs to return the value of cost field
 */


// Carpet class represents a carpet with a cost per square meter
public class Carpet {

    // Instance variable to store the cost of the carpet per square meter
    double cost;

    // Constructor to initialize the carpet cost
    public Carpet(double cost) {
        // If the provided cost is less than 0, set cost to 0
        // Otherwise, assign the provided cost
        if (cost < 0) {
            this.cost = 0;
        } else {
            this.cost = cost;
        }
    }

    // Method to get the cost of the carpet
    public double getCost() {
        return cost;
    }
}