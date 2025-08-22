package PolymorphismConcept;

public class Calculator {
	// Overloaded method with one int parameter
		public int add(int a) {
			return a + 10;
		}

		// Overloaded method with two int parameters
		public int add(int a, int b) {
			return a + b;
		}

		// Overloaded method with different parameter types
		public double add(double a, double b) {
			return a + b;
		}

		public static void main(String[] args) {
			Calculator calc = new Calculator();
//			System.out.println(calc.add(5)); // Output: 15
			int result = calc.add(8);
			System.out.println(result);
			System.out.println(calc.add(5, 3)); // Output: 8
			System.out.println(calc.add(2.5, 3.5)); // Output: 6.0
			
		}


	}
