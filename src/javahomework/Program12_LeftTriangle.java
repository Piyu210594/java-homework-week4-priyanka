package javahomework;

/**
 * Display left angle triangle of * using nested for loops
 *
 *        *
 *      * *
 *    * * *
 *  * * * *
 * * * * * *
 */

public class Program12_LeftTriangle {

        public static void main(String[] args) {
            int rows = 5; // Number of rows

            for (int i = 1; i <= rows; i++) {           // Loop for each row
                // Print spaces
                for (int j = rows; j > i; j--) {
                    System.out.print(" ");             // Print space
                }
                // Print stars "*"
                for (int k = 1; k <= i; k++) {
                    System.out.print("*");             // Print star
                }
                System.out.println();                  // Move to next row
            }
        }
    }

