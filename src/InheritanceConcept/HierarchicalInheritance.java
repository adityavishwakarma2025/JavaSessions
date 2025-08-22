package InheritanceConcept;
//Parent Class
class Animal3 {
	void eat() {
		System.out.println("--- This animal eats food.");
	}
}

//Child Class 1
class Dog3 extends Animal3 {
	void bark() {
		System.out.println("---- Dog barks.");
	}
}

//Child Class 2
class Cat3 extends Animal3 {
	void meow() {
		System.out.println("---- Cat meows.");
	}
}

public class HierarchicalInheritance {

	public static void main(String[] args) {
		Dog3 d = new Dog3();
		d.eat();  // inherit method from parent
		d.bark(); // own method
		
		Cat3 c = new Cat3();
		c.eat(); // inherit method from parent
		c.meow(); // own method
		
	}

}
