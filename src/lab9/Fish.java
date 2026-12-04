package lab9;

public class Fish extends Animal implements Swimmable {

	public Fish (String name) {
		super(name);
		animalType = AnimalType.Fish;
	}
	
	@Override
	public void swim(){
		System.out.println("Fish swims" );
	}
}
