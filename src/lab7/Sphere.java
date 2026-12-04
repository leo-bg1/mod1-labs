package lab7;

import java.awt.Color;
import java.awt.Point;

public class Sphere extends Circle {


public Sphere (Color color, Point position, int radius) {
	super(color, position, radius);
}

public double getVolume() {
	return 4.0/3.0 * Math.PI * getRadius() * getRadius() * getRadius();
}

@Override
public String getCharacteristics() {
	return super.getCharacteristics()
			+ ", Volume: " + getVolume();
}
}