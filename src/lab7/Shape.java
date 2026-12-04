package lab7;

import java.awt.Color;
import java.awt.Point;

public abstract class Shape {

    private Color color;
    private Point position;

    public Shape(Color color, Point position) {
        this.color = color;
        this.position = position;
    }

    public Color getColor() {
        return color;
    }

    public Point getPosition() {
        return position;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public String getCharacteristics() {
        return "Color: " + color
                + ", Position: " + position;
    }
}