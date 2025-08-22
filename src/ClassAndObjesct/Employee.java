package ClassAndObjesct;

public class Employee {
	
	//class variables:
		//object/instance variables
		String name;
		int age;
		double salary;
		boolean isPermanent;
		char gender;
		
		public void walk() {
			System.out.println("--- Walk method ----");
		}
		
		public void eat() {
			System.out.println("--- Eat method ----");
		}
		
		
		public static void main(String[] args) {
			// Class: Category, Blueprint, template
			// Object: physical entity
			// Class: data members [variable, method]
			// create the object of the class: using new keyword/instance of the class
			
			Employee e = new Employee();
			// Employee -- class name
			// e --> obj reference name
			// new Employee(); -- object

			e.name = "Tom";
			e.age = 30;
			e.salary = 12.33;
			e.isPermanent = true;
			e.gender = 'm';
			
			
			System.out.println(e.name + " " + e.age + " " + e.salary + " " + e.isPermanent + " " + e.gender);
			e.walk();
			e.eat();
			
			Employee e1 = new Employee();
			
			System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.isPermanent + " " + e1.gender);
			
			// object with null reference
			Employee obj = new Employee();
//			obj = null;  // NullPointerException: NPE
			obj.name = "Lisa";
			System.out.println(obj.name);		
			
		}
	}


