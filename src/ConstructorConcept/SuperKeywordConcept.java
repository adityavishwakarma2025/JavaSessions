package ConstructorConcept;

class Animal {
	String type = "Animal";

	Animal() {
		System.out.println("Animal constructor called");
	}

	void sound() {
		System.out.println("Animal makes a sound");
	}
}

class Dog extends Animal {
	String type = "Dog";

	Dog() {
		super(); // calls Animal constructor
		System.out.println("Dog constructor called");
	}

	void printType() {
		System.out.println("Type in subclass: " + type);
		System.out.println("Type in superclass: " + super.type);
	}

	void sound() {
		super.sound(); // calls Animal's sound()
		System.out.println("Dog barks");
	}
}

public class SuperKeywordConcept {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.printType();
		d.sound();
	}
}
