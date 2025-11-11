package javahomework;

import java.util.Scanner;

/**
 * Write a method named sumFirstAndLastDigit with one parameter of type int called number.
 * The method needs to find the first and the last digit of the parameter number passed to the method, using a loop and return the sum of the first and the last digit of that number.
 * If the number is negative then the method needs to return -1 to indicate an invalid value.
 */

public class Program4_FirstAndLastDigitSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two digit number: ");
        int num = sc.nextInt();
        System.out.println(sumFirstAndLastDigit(num));
    }

    public static int sumFirstAndLastDigit(int number) {
        // Check for negative number
        if (number < 0) {
            return -1;
        }

        int lastDigit = number % 10; // Get the last digit

        // Loop to find the first digit
        while (number >= 10) {
            number = number / 10; // Remove the last digit until one digit is left
        }

        int firstDigit = number; // Remaining number is the first digit

        // Return the sum of first and last digit
        return firstDigit + lastDigit;
    }
}
