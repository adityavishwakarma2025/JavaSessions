package InheritanceConcept;

//Interface 1
interface Animal4 {
	void eat();
}

//Interface 2
interface Mammal2 {
	void walk();
}

//Implementing both interfaces
class Horse implements Animal4, Mammal2 {
	public void eat() {
		System.out.println("Horse eats food.");
	}

	public void walk() {
		System.out.println("Horse walks on four legs.");
	}
}

public class MultipleInheritance {
	public static void main(String[] args) {
		Horse myHorse = new Horse();
		myHorse.eat();
		myHorse.walk();
	}


	}


