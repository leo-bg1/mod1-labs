package lab9;

public class Penguin extends Bird implements Swimmable {
	
	public Penguin (String name) {
		super(name);
		animalType = AnimalType.Bird;
	}
	
	@Override
	public void makeNest() {
		System.out.println("Penguin makes nest");
	}

	@Override
	public void swim() {
	    System.out.println("Penguin swims");
	}

}
