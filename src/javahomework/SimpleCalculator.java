package javahomework;

/**
 * Write a class with the name SimpleCalculator.
 * The class needs two fields (instance variables) with names firstNumber and secondNumber both of type double.
 * Write the following methods (instance methods):
 * Method named getFirstNumber without any parameters, it needs to return the value of the firstNumber field.
 * Method named getSecondNumber without any parameters, it needs to return the value of the secondNumber field.
 * Method named setFirstNumber with one parameter of type double, it needs to set the value of the firstNumber field.
 * Method named setSecondNumber with one parameter of type double, it needs to set the value of the secondNumber field.
 * Method named getAdditionResult without any parameters, it needs to return the result of adding the field values of firstNumber and secondNumber.
 * Method named getSubtractionResult without any parameters, it needs to return the result of subtracting the field values of the secondNumber from the firstNumber.
 * Method named getMultiplicationResult without any parameters, it needs to return the result of multiplying the field values of firstNumber and secondNumber.
 * Method named getDivisionResult without any parameters, it needs to return the result of dividing the field values of firstNumber by the secondNumber.
 * In case the value of secondNumber is 0 then return 0.
 */

public class SimpleCalculator {

    // Instance variables to store the two numbers
    double firstNumber, secondNumber;

    // Setter for firstNumber
    public void setFirstNumber(double firstNumber) {
        this.firstNumber = firstNumber;
    }

    // Setter for secondNumber
    public void setSecondNumber(double secondNumber) {
        this.secondNumber = secondNumber;
    }

    // Getter for firstNumber
    public double getFirstNumber() {
        return firstNumber;
    }

    // Getter for secondNumber
    public double getSecondNumber() {
        return secondNumber;
    }

    // Method to add the two numbers and return the result
    public double getAdditionResult() {
        return firstNumber + secondNumber;
    }

    // Method to subtract the second number from the first
    public double getSubtractionResult() {
        return firstNumber - secondNumber;
    }

    // Method to multiply the two numbers
    public double getMultiplicationResult() {
        return firstNumber * secondNumber;
    }

    // Method to divide the first number by the second
    // If the second number is 0, return 0 to avoid division by zero
    public double getDivisionResult() {
        if (secondNumber == 0) {
            return 0;
        } else {
            return firstNumber / secondNumber;
        }
    }

    // Main method for testing the SimpleCalculator class
    public static void main(String[] args) {

        // Create a new instance of SimpleCalculator
        SimpleCalculator calculator = new SimpleCalculator();

        // Set values and display results for addition and subtraction
        calculator.setFirstNumber(5.0);
        calculator.setSecondNumber(4);
        System.out.println("add= " + calculator.getAdditionResult());
        System.out.println("subtract= " + calculator.getSubtractionResult());

        // Change the values and display results for multiplication and division
        calculator.setFirstNumber(5.25);
        calculator.setSecondNumber(0);
        System.out.println("multiply= " + calculator.getMultiplicationResult());
        System.out.println("divide= " + calculator.getDivisionResult());
    }
}
