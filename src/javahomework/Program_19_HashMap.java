package javahomework;
/**
 * Create a HashMap object called people that will store String keys and Integer values:
 * And use for each loop to iterate the value from Map.
 */

import java.util.HashMap;
import java.util.Map;

public class Program_19_HashMap {

    public static void main(String[] args) {
        // Create a HashMap to store key-value pairs
        // Key is Integer, Value is String
        Map<Integer, String> people = new HashMap<>();

        // Add entries to the HashMap using put(key, value)
        people.put(1, ":Piyu");
        people.put(2, ":Digvir");
        people.put(3, ":Sonu");
        people.put(4, ":Ankit");
        people.put(5, ":Priyanka");

        // Print the entire HashMap
        System.out.println(people);

        // Iterate through the HashMap using entrySet()
        // Each entry is of type Map.Entry<Integer, String>
        for (Map.Entry<Integer, String> peopleName : people.entrySet()) {
            // Print key and value of each entry
            System.out.println(peopleName.getKey() + " " + peopleName.getValue());
        }
    }
}
