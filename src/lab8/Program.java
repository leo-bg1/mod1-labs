package lab8;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		ArrayList<Car> cars = new ArrayList<>();
		cars.add(new Car("Honda", 60));
		cars.add(new Car ("Toyota", 40));
		cars.add(new RacingCar("Ferrari", 150, "Leo", 50));
		cars.add(new RacingCar("Lambo", 210, "Ryan", 80));
		
		processCars(cars);
	}

	public static void processCars(ArrayList<Car> cars) {
		for (Car c : cars) {
			c.getToSixty();
			c.accelerate(2);
			System.out.println(c.getModel() 
					+ " Speed: " + c.getSpeed());
			if (c instanceof RacingCar) {
				RacingCar rc = (RacingCar) c;
				System.out.println(rc.getDriver());
     	}	
	 }
 }
}
