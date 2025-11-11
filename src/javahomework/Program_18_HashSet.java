package javahomework;

import java.util.HashSet;

/**
 * Use a HashSet that stores Integer Objects. Store the number 4, 7 and 8 to Sets.
 * Show which numbers between 1 and 10 are in the set. (Hint: use for loop and if else)
 */

public class Program_18_HashSet {

    public static void main(String[] args) {
        // Create a HashSet to store Integer values
        HashSet<Integer> numbers = new HashSet<>();

        // Add elements to the HashSet
        numbers.add(4);
        numbers.add(7);
        numbers.add(8);

        // Print the HashSet
        // Note: HashSet does not guarantee the order of elements
        System.out.println(numbers);

        // Loop from 1 to 10 to check which numbers are present in the HashSet
        for (int i = 1; i <= 10; i++) {
            // contains() method checks if the HashSet contains the given element
            if (numbers.contains(i)) {
                System.out.println(i + " is in the set."); // Element is present
            } else {
                System.out.println(i + " is not in the set"); // Element is absent
            }
        }
    }

}