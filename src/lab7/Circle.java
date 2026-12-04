package lab7;

import java.awt.Color;
import java.awt.Point;

public class Circle extends Shape {

    private int radius;

    public Circle(Color color, Point position, int radius) {
        super(color, position);
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    public int getRadius() {
        return radius;
    }

    public int getDiameter() {
        return radius * 2;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    @Override
    public String getCharacteristics() {
        return super.getCharacteristics()
                + ", Radius: " + radius;
    }
}