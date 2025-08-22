package PolymorphismConcept;

class Animal { // parent class
	public void sound() {
		System.out.println("Animal makes a sound");
	}
}

class Dog extends Animal {
	// Overriding the sound() method
	@Override
	public void sound() {
		System.out.println("Dog barks");
	}
}

public class OverridingExample {
	public static void main(String[] args) {
		Animal a = new Animal();
		Animal d = new Dog(); // Polymorphism (Upcasting)
		a.sound(); // Output: Animal makes a sound
		d.sound(); // Output: Dog barks
		
//		Dog d1 = new Animal();  // downcasting - giving compile error

	} 
}
