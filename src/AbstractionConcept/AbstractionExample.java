package AbstractionConcept;

//Abstract class
abstract class Animal {
	// Abstract method (no body)
	abstract void sound();

	// Concrete method
	void sleep() {
		System.out.println("Sleeping...");
	}
}

//Subclass Dog provides implementation for abstract method
class Dog extends Animal {
	void sound() {
		System.out.println("Dog barks");
	}
}

public class AbstractionExample {
	public static void main(String[] args) {

		Animal obj = new Dog(); // upcasting
		obj.sound(); // Output: Dog barks
		obj.sleep(); // Output: Sleeping...

	}
}
