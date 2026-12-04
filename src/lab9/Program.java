package lab9;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		
		ArrayList<Animal> animals = new ArrayList<>();
		animals.add(new Fish ("Nemo"));
		animals.add(new Penguin ("Happy feet"));
		animals.add(new Duck ("Donald"));

	for (Animal animal: animals){
		System.out.println(animal.getName());
		
	if (animal instanceof Bird) {
		Bird bird = (Bird) animal;
		bird.makeNest();
		
	if (animal instanceof Flyable){
		Flyable flyable = (Flyable) animal;
		flyable.fly();
	}
	
	if (animal instanceof Swimmable) {
		Swimmable swimmable = (Swimmable) animal;
		swimmable.swim();
	}
	}
	}
		
	}
}
