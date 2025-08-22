package AbstractionConcept;

interface Vehicle { // parent1
	void start();
}

interface Vehicle2 { // parent2
	void horn();
}

class Car implements Vehicle, Vehicle2 { // child

	@Override
	public void start() {
		System.out.println("Car is starting...");
	}

	@Override
	public void horn() {
		System.out.println("Car horn");

	}

}

public class InterfaceExample {

	public static void main(String[] args) {

		
		Vehicle v = new Car();
		v.start();
		
		Vehicle2 v2 = new Car();
		v2.horn();
		
	}

	}


