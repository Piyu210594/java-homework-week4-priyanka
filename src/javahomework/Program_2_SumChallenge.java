package javahomework;

import java.util.Scanner;

/**
 * Write a method with the name sumDigits that has one int parameter called number.
 * If the parameter is >= 10 then the method should process the number and return sum of all digits, otherwise return -1 to indicate an invalid value.
 * The numbers from 0-9 have 1 digit so we don't want to process them;
 * also we don't want to process negative numbers, so also return -1 for negative numbers.
 */
public class Program_2_SumChallenge {
    // Method to sum all digits of a number
    public static int sumDigits(int num) {
        int sum = 0;
        if (num < 10) {
            return -1;  // Return -1 for invalid numbers
        }
        // Loop to extract and add digits
        while (num > 0) {
            int digit = num % 10; // Get last digit
            sum += digit;            // Add it to sum
            num = num / 10;    // Remove the last digit
        }

        return sum; // Return total sum of digits

    }
    // Main method to test the sumDigits method
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any digits: ");
        int num=sc.nextInt();
        System.out.println("Sum of digits in "+num+ "  = " + sumDigits(num));

    }
}

