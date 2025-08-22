package InheritanceConcept;

//Grandparent Class
class Animal2 {
	void eat() {
		System.out.println("This animal eats food.");
	}
}
//Parent Class
class Mammal extends Animal2 {
	void walk() {
		System.out.println("Mammals can walk.");
	}
}
//Child Class
class Cat extends Mammal {
	void meow() {
		System.out.println("Cat Meows.");
	}
}
public class MultilevelInheritance {

	public static void main(String[] args) {
	 Cat c = new Cat();
	 c.eat();// inherited method from Animal 2 (grandparent)
	 c.walk();// inherited method from mammal (parent)
	 c.meow();// own method
	 

	}

}
