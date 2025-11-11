package javahomework;

import java.util.Scanner;

/**
 * Write a method named getEvenDigitSum with one parameter of type int called number.
 * The method should return the sum of the even digits within the number.
 * If the number is negative, the method should return -1 to indicate an invalid value.
 */
public class Program_8_EvenDigitSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int number = sc.nextInt();
        System.out.println(getEvenDigitSum(number));
    }

    // Method to calculate the sum of even digits in a number
    public static int getEvenDigitSum(int number) {
        // Check if the number is negative
        if (number < 0) {
            return -1; // Return -1 for invalid input
        }

        int sum = 0; // Initialize sum of even digits

        // Loop through each digit of the number
        while (number > 0) {
            int num = number % 10; // Extract the last digit
            if (num % 2 == 0) {   // Check if the digit is even
                sum += num;       // Add even digit to sum
            }
            number = number / 10;            // Remove the last digit
        }

        return sum; // Return the total sum of even digits
    }
}

