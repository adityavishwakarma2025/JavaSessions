package ConstructorConcept;

public class Employee {
	String name;
	int age;
	double salary;
	String dob;

//constructor:
//name: className
//const.. is having the same name as the class name
//const.. will be called when you create the object
//const... is not a function
//const... can not return anything, can not be void also, there is no return type
//const.. can be overloaded

	public Employee() { // 0 param const.. default const..
		System.out.println("default 0 param const...");
	}

	public Employee(int i) {
		System.out.println("1 param const.." + i);
	}

	public Employee(int i, String p) {
		System.out.println("2 params const.." + i + p);
	}

	public Employee(String i, int p) {
		System.out.println("2 params const.." + i + p);
	}
	
	public Employee(double s) {
		System.out.println("1 param ... " + s);
	}

	public static void main(String[] args) {
		
		Employee e1 = new Employee(10);
		Employee e2 = new Employee();
		Employee e3 = new Employee(100, "selenium");
		Employee e4 = new Employee(20.5);
		
	}

}
