package javahomework;

import java.util.ArrayList;

/**
 *  Declare following two arrylist and compare it.
 *  ArrayList<String> c1= new ArrayList<String>();
 *  c1.add("Red");
 *  c1.add("Green");
 *  c1.add("Black");
 *  c1.add("White");
 *  c1.add("Pink");
 *  ArrayList<String> c2= new ArrayList<String>();
 *  c2.add("Red");
 *  c2.add("Green");
 *  c2.add("Black");
 *  c2.add("Pink");
 */

public class Program20_ArrayList {

    public static void main(String[] args) {
        // Create the first ArrayList of Strings named c1
        ArrayList<String> c1 = new ArrayList<String>();
        c1.add("Red");   // Add "Red" to c1
        c1.add("Green"); // Add "Green" to c1
        c1.add("Black"); // Add "Black" to c1
        c1.add("White"); // Add "White" to c1
        c1.add("Pink");  // Add "Pink" to c1

        // Create the second ArrayList of Strings named c2
        ArrayList<String> c2 = new ArrayList<String>();
        c2.add("Red");   // Add "Red" to c2
        c2.add("Green"); // Add "Green" to c2
        c2.add("Black"); // Add "Black" to c2
        c2.add("Pink");  // Add "Pink" to c2

        // Compare the two ArrayLists for equality
        // The equals() method checks if both lists have the same elements in the same order
        boolean compare = c1.equals(c2);

        // Print the result of comparison
        System.out.println("Comparison of two ArrayLists: " + compare);
    }

}
