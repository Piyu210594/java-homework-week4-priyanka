package javahomework;

import java.util.Scanner;

/**
 * Use the hasNextInt() method from the scanner to check if the user has entered an int value.
 * If hasNextInt() returns false, print the message Invalid Number. Continue reading until you have read 10 numbers.
 * Use the nextInt() method to get the number and add it to the sum.
 * Before the user enters each number, print the message Enter number
 * where x represents the count, i.e. 1, 2, 3, 4, etc.
 * For example, the first message printed to the user would be Enter number
 * #1:, the next Enter number #2:, and so on.
 */

public class Program_1_SumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = 1;
        int sum = 0;

        // Loop until 10 valid numbers are entered
        while (count <= 10) {
            System.out.print("Enter number #" + count + ": ");

            if (scanner.hasNextInt()) {  // Check for valid integer input
                int number = scanner.nextInt();
                sum = addToSum(sum, number); // Call method to add number
                count = count + 1; // Count only valid inputs
            } else {
                System.out.println("Invalid Number");
            }

            scanner.nextLine(); // Clear invalid input or newline
        }

        System.out.println("The sum of the 10 numbers is: " + sum);
        scanner.close();
    }

    // Method to add a number to the running sum
    public static int addToSum(int currentSum, int number) {
        return currentSum + number;
    }
}





