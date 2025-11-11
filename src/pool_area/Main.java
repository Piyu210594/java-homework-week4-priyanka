package pool_area;

/**
 * Write a class with the name Main that contains the main method.
 */

// The Main class is used to test the Rectangle and Cuboid classes
public class Main {

    // The main method is the entry point of the program
    public static void main(String[] args) {

        // Create a Rectangle object with width = 5 and length = 10
        Rectangle rectangle = new Rectangle(5, 10);

        // Display the width, length, and area of the rectangle
        System.out.println("rectangle.width= " + rectangle.getWidth());
        System.out.println("rectangle.length= " + rectangle.getLength());
        System.out.println("rectangle.area= " + rectangle.getArea());

        // Create a Cuboid object with width = 5, length = 10, and height
        Cuboid cuboid = new Cuboid(5, 10, 5);

        // Display the width, length, area (base area), height, and volume of the cuboid
        System.out.println("cuboid.width= " + cuboid.getWidth());
        System.out.println("cuboid.length= " + cuboid.getLength());
        System.out.println("cuboid.area= " + cuboid.getArea());
        System.out.println("cuboid.height= " + cuboid.getHeight());
        System.out.println("cuboid.volume= " + cuboid.getVolume());
    }
}