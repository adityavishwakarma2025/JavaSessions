package InheritanceConcept;


//Parent Interface 1
interface Animal5 {
	void eat();
}

//Parent Interface 2
interface Mammal3 {
	void walk();
}

//Child Class (Implementing Multiple Interfaces)
class Dog2 implements Animal5, Mammal3 {
	public void eat() {
		System.out.println("Dog eats food.");
	}

	public void walk() {
		System.out.println("Dog walks on four legs.");
	}
}

//Another Class Inheriting from Dog
class Puppy extends Dog2 {
	void weep() {
		System.out.println("Puppy weeps.");
	}
}

public class HybridInheritance {

	public static void main(String[] args) {
		
		Puppy myPuppy = new Puppy();
		myPuppy.eat();
		myPuppy.walk();
		myPuppy.weep();
		

	}

}
