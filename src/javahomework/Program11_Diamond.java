package javahomework;

/**
 * Write a program in Java to display the pattern like a diamond. While loop
 *                      *
 *                     ***
 *                    *****
 *                   *******
 *                  *********
 *                 ***********
 *                *************
 *                 ***********
 *                  *********
 *                   *******
 *                    *****
 *                     ***
 *                      *
 */

public class Program11_Diamond {
        public static void main(String[] args) {
            int num = 5; // height of half diamond
            int i = 1;

            //Upper half of diamond
            while (i <= num) {
                int j = 1;

                // Print leading spaces
                while (j <= num - i) {
                    System.out.print(" ");
                    j++;
                }

                // Print stars
                j = 1;
                while (j <= (2 * i - 1)) {
                    System.out.print("*");
                    j++;
                }

                System.out.println(); // Move to next line
                i++;
            }

            // --- Lower half of diamond ---
            i = num - 1;
            while (i >= 1) {
                int j = 1;

                // Print leading spaces
                while (j <= num - i) {
                    System.out.print(" ");
                    j++;
                }

                // Print stars
                j = 1;
                while (j <= (2 * i - 1)) {
                    System.out.print("*");
                    j++;
                }

                System.out.println(); // Move to next line
                i--;
            }
        }
    }

