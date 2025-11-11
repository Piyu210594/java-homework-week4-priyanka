package javahomework;

import java.util.Scanner;

/**
 * Write a method called isPalindrome with one int parameter called number.
 * The method needs to return a boolean.
 * It should return true if the number is a palindrome number otherwise it should return false.
 */

public class Program_3_PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        sc.close();

        if (palindromeNum(number)) {
            System.out.println(number + " is a Palindrome number.");
        } else {
            System.out.println(number + " is not a Palindrome number.");
        }
    }

    // Method to check if a number is palindrome
    public static boolean palindromeNum(int number) {
        if (number < 0) {
            return false; // Negative numbers are not palindromes
        }
        int originalNumber = number;
        int reverse = 0;

        // Reverse the number
        while (number != 0) {
            int lastDigit = number % 10;          // Get the last digit
            reverse = (reverse * 10) + lastDigit; // Add last digit to reverse
            number = number / 10;                 // Remove last digit
        }

        // Compare original and reversed number
        return originalNumber == reverse;
    }
}

