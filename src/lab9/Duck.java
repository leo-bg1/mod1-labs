package lab9;

public class Duck extends Bird implements Flyable, Swimmable{
	
	public Duck (String name) {
		super(name);
		animalType = AnimalType.Bird;
	}
	
	@Override
	public void fly() {
		System.out.println("Duck flaps");
	}
	
	@Override
	public void swim() {
		System.out.println("Duck swims");
	}
	
	@Override
	public void makeNest() {
	    System.out.println("Duck makes a nest");
	}
}
