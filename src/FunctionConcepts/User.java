package FunctionConcepts;
public class User {
	// function/method -- non static -- data member of the class
	// function will have its own body in the class
	// can not create a function inside another function
	// but I can call the function from another function
	//function will always return a single value not the multiple values
	// 1. no input and no return
	// void -- no return: can not return anything
	public void test() {
		System.out.println("test method");
	}
	public void click() {
		System.out.println("click on button");
		return; // blank return: void
	}
	// 2. no input but some return:
	// return type: int
	public int add() {
		System.out.println("add method");
		int a = 100;
		int b = 200;
		int c = a + b;
		System.out.println(c);
		return c;
	}
	// return type: String
	public String getTrainerName() {
		String name = "Naveen";
		String name1 = "Tom";
		return name;
	}
	// 3. some input and some return:
	// return type: int
	// params: 2
	public int sum(int a, int b) {
		System.out.println("sum method");
		int z = a + b;
		return z;
	}
	public double getFinalBillingAmount(double foodBill, double drinksBill, double tax) {
		System.out.println("calculating the final bill");
		double finalBill = foodBill + drinksBill + tax;
		return finalBill;
	}
	public boolean isUserActive(String userName) {
		System.out.println("checking user " + userName + " is active");
		if (userName.equals("admin")) {
			return true;
		} else {
			return false;
		}
	}
	public static void main(String[] args) {
		// how to call non static method: create the object of the class
		User u1 = new User();
		u1.test();// calling the function
		int s1 = u1.add();
		System.out.println(s1 - 10);
		String n1 = u1.getTrainerName();
		System.out.println(n1);// Naveen
		if (n1.equals("Naveen")) {
			System.out.println("then only i'll join");
		} else {
			System.out.println("I wont join the training");
		}
		int t1 = u1.sum(10, 20);// calling function by passing two arguments/value: call by value
		System.out.println(t1);
		int t2 = u1.sum(20, -5);
		System.out.println(t2);
		double amt = u1.getFinalBillingAmount(200.12, 56.66, 3.2);
		System.out.println(amt - 30);
		u1.getFinalBillingAmount(100, 20, 0.0);
		if (u1.isUserActive("admin")) {
			System.out.println("login to app");
		} else {
			System.out.println("not able to find that user....");
		}
	}
}


