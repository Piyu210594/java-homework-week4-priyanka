package javahomework;

import java.util.Scanner;

/**
 * Print the sequence 1 1 2 3 5 8 13 21 (Fibonacci number)
 */

public class Program_6_FibonacciNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value: "); // Fibonacci numbers to print
        int limit = sc.nextInt();
        fibonacciSeries(limit);

    }

    public static void fibonacciSeries(int num) {
        int first = 1, second = 1;
        System.out.print(first + " " + second + " "); // Print first two numbers
        for (int i = 3; i <= num; i++) {
            int sum = first + second; // sum number = sum of previous two
            System.out.print(sum + " ");
            first = second;    // Update first
            second = sum;   // Update second;

        }

    }


}
