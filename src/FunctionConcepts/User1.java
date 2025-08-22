package FunctionConcepts;

public class User1 {

	public static int sum(int a, int b) {  // static method
		int sum = a+b;
//		System.out.println(sum);
		return sum;
	}
	
	public void test() { // non-static method
		System.out.println("test method");
	}

	public static void main(String[] args) {

		int result = sum(5, 2);
		System.out.println("Result is: " + result);
		
		User1 obj = new User1();  // To call non-static method, we have to create object of the class
		obj.test();
//		test();
		
	}

}