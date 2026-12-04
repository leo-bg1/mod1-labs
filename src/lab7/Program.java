package lab7;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        // Create a Rectangle
        Rectangle rectangle = new Rectangle(
                Color.RED,
                new Point(10, 20),
                30,
                40);

        // Create a Circle
        Circle circle = new Circle(
                Color.BLUE,
                new Point(50, 60),
                15);

        // Create a Sphere
        Sphere sphere = new Sphere(
                Color.GREEN,
                new Point(100, 120),
                10);

        // Print each object's characteristics
        System.out.println(rectangle.getCharacteristics());
        System.out.println(circle.getCharacteristics());
        System.out.println(sphere.getCharacteristics());

        // Create an ArrayList that stores Shape objects
        ArrayList<Shape> shapes = new ArrayList<>();

        // Add the different shapes to the list
        shapes.add(rectangle);
        shapes.add(circle);
        shapes.add(sphere);

        // Display each shape's colour and position
        for (Shape shape : shapes) {
            System.out.println(
                    "Color: " + shape.getColor()
                    + ", X: " + shape.getPosition().x
                    + ", Y: " + shape.getPosition().y);
        }
    }
}