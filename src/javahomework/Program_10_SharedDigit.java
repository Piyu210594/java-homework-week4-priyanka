package javahomework;

/**
 * Write a method named hasSharedDigit with two parameters of type int.
 * Each number should be within the range of 10 (inclusive) - 99 (inclusive).
 * If one of the numbers is not within the range, the method should return false.
 * The method should return true if there is a digit that appears in both numbers, such as 2 in 12 and 23; otherwise,the method should return false.
 * EXAMPLE INPUT/OUTPUT:
 * hasSharedDigit(12, 23); → should return true since the digit 2 appears in both numbers
 * hasSharedDigit(9, 99); → should return false since 9 is not within the range of 10-99
 * hasSharedDigit(15, 55); → should return true since the digit 5 appears in both numbers NOTE: The method hasSharedDigit should be defined as public static
 */
public class Program_10_SharedDigit {
    public static boolean hasSharedDigit(int x, int y) {
        if (x < 10 || x > 99 || y < 10 || y > 99) {
            return false;
        }
        // Extract digits
        int num1FirstDigit = x / 10;
        int num1LastDigit = x % 10;
        int num2FirstDigit = y / 10;
        int num2LastDigit = y % 10;
        // Check for shared digits
        if (num1FirstDigit == num2FirstDigit || num1FirstDigit == num2LastDigit || num1LastDigit == num2FirstDigit || num1LastDigit == num2LastDigit) {
            return true;
        } else {
            // no shared digit
            return false;
        }
    }
    // main method for testing
    public static void main(String[] args) {
        System.out.println(hasSharedDigit(12, 23)); // true
        System.out.println(hasSharedDigit(10, 99));  // false
        System.out.println(hasSharedDigit(15, 55)); // true
        System.out.println(hasSharedDigit(16, 67)); // true
    }
}
