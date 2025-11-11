package javahomework;

/**
 * Display right angle triangle of @ using nested for loops
 *
 * @
 * @@
 * @@@
 * @@@@
 * @@@@@
 */
public class Program_5_RightAngelTriangle {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) //Outer loop
        {
            // Inner loop prints '@' i times in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("@");
            }
            // Move to the next line after printing each row
            System.out.println();
        }
    }
}
