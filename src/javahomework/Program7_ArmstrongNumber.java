package javahomework;
/**
 * Write a program to input any number and check if it Armstrong number or not
 * 153 = (1*1*1)+(5*5*5)+(3*3*3)
 * where:   (1*1*1)=1   (5*5*5)=125   (3*3*3)=27 So:   1+125+27=153
 */

import java.util.Scanner;

public class Program7_ArmstrongNumber {

    // Method to check if a number is Armstrong
    public static boolean validateArmstrong(int number) {
        int inputNumber = number;
        int sum = 0;

        // Calculate the sum of cubes of each digit
        while (number != 0) {
            int digit = number % 10;      // Get last digit
            sum += digit * digit * digit; // Cube it and add to sum
            number = number / 10;                 // Remove last digit
        }

        // Return true if sum equals original number
        return sum == inputNumber;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int num = sc.nextInt();
        sc.close();

        // Check and print result
        if (validateArmstrong(num)) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is not an Armstrong number.");
        }
    }
}


