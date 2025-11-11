package javahomework;

import java.util.Scanner;

/**
 * Write a programme to input any number and check if it is prime or not.
 * (Prime number is a number that is greater than 1 and divided by 1 or itself only.
 * In other words, prime numbers can't be divided by other numbers than itself or 1.
 * For example 2, 3, 5, 7, 11, 13, 17.... are the prime numbers.)
 */
public class Program9_Prime {

    public static void main(String[] args) {
        // Create Scanner object to read input from the user
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter any number
        System.out.println("Enter any number: ");
        int num = sc.nextInt(); // Read the number from the user

        // Call the method primeNumber to check if the input number is prime
        primeNumber(num);

        // Close the scanner to free system resources
        sc.close();
    }

    // Method to check if a number is prime
    public static void primeNumber(int num) {
        // If the number is less than or equal to 1, it's not prime
        if (num <= 1) {
            System.out.println(num + " is NOT a Prime Number.");
        }
        // If the number is 2, it is prime (in special case)
        else if (num == 2) {
            System.out.println(num + " is a Prime Number.");
        }
        // For numbers greater than 2
        else {
            boolean isPrime = true; // Assume the number is prime

            // Loop from 2 to num/2 to check if num is divisible by any number
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) { // If divisible, it's not prime
                    isPrime = false;
                    break; // Exit the loop early since we found a factor
                }
            }

            // Print the result based on the value of isPrime
            if (isPrime) {
                System.out.println(num + " is a Prime Number.");
            } else {
                System.out.println(num + " is NOT a Prime Number.");
            }
        }
    }
}



