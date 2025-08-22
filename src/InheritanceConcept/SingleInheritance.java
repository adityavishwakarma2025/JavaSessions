package InheritanceConcept;

class Animal { // parent class
	void eat() {
		System.out.println("Animal eats food");
	}
}

class Dog extends Animal { // child class
	void bark() {
		System.out.println("Dog barks");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.bark();//inherited method
		d.eat();//child class method
	

	}   

}
