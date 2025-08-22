package Helloworld;

public class OperatorsConcept {

	public static void main(String[] args) {
		// Arithmetic operators ==> + - * / %
		// Relational operators ==> == != > < >= <=
		// Logical operators ==> && (AND), || (OR), ! (NOT)
		// Assignment operators ==> = += -= *= /=

//				// concatenation
//				String firstName = "Aditya";
//				String lastName = "Vishwakarma";
//				System.out.println(firstName + lastName);

		int num1 = 19;
		int num2 = 5;

		int sum;
		int sub;
		int mult;
		int div;
		int rem;

		sum = num1 + num2;
		sub = num1 - num2;
		mult = num1 * num2;
		div = num1 / num2;
		rem = num1 % num2;

		System.out.println("Sum is = " + sum);
		System.out.println("Subtraction is = " + sub);
		System.out.println("Multiplication is = " + mult);
		System.out.println("Division is = " + div);
		System.out.println("remainder is = " + rem);

		System.out.println("------------------------------");

//				int a = 9/0;
//				System.out.println(a);   // ArithmeticException Error: / by zero

		System.out.println(0 / 9); // 0

//				System.out.println(0/0);  // AE

		System.out.println(0 / 9.0); // 0.0
		System.out.println(9 / 0.0); // Infinity
		System.out.println(9.0 / 0); // Infinity
		System.out.println(0.0 / 0.0); // NaN

	}

}
