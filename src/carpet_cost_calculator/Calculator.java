package carpet_cost_calculator;

/**
 * Write a class with the name Calculator. The class needs two fields (instance variables) with name floor of type Floor and carpet of type Carpet.
 * The class needs to have one constructor with parameters floor of type Floor and carpet of type Carpet and it needs to initialize the fields.
 * Write the following methods (instance methods):
 * Method named getTotalCost without any parameters, it needs to return the calculated total cost to cover the floor with a carpet.
 */

// Calculator class calculates the total cost of carpeting a floor
public class Calculator {

    // Instance variables
    // 'floor' represents the floor dimensions
    // 'carpet' represents the carpet cost per square meter
    Floor floor;
    Carpet carpet;

    // Constructor to initialize the Calculator with a Floor and a Carpet
    public Calculator(Floor floor, Carpet carpet) {
        this.floor = floor;   // Assign the floor object
        this.carpet = carpet; // Assign the carpet object
    }

    // Method to calculate the total cost to cover the floor with the carpet
    public double getTotalCost() {
        // Multiply the area of the floor by the cost of the carpet
        return floor.getArea() * carpet.getCost();
    }

}

