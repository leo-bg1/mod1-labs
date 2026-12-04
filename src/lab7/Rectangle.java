package lab7;

import java.awt.Color;
import java.awt.Point;

public class Rectangle extends Shape {
	private int sideA;
	private int sideB;

public Rectangle(Color color, Point position, int sideA, int sideB) {

super (color, position);
this.sideA = sideA;
this.sideB = sideB;
}

public int getArea() {
	return sideA * sideB;
}

public int getCircumference() {
return (sideA +sideB) * 2;
}

@Override
public String getCharacteristics() {
	return super.getCharacteristics()
			+ ", sideA: " + sideA			
			+ ", sideB: " + sideB;
}


}


