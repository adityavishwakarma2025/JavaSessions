package Helloworld;

public class IFElseConcept {

	public static void main(String[] args) {
		// If - else statement

				int a = 10;
				int b = 20;

//				System.out.println(a < b);  // output: true or false

				if (a == b) {
					System.out.println("PASS");
				} else {
					System.out.println("FAIL");
				}

//				if(true) {
//					System.out.println("PASS");
//				}
//				else {
//					System.out.println("FAIL");  // Dead Code
//				}

				// if--if--if else: nested if else
				int number = 65;
				if (number <= 100) {// true
					if (number >= 95) {// false
						System.out.println("Grade A");
						if (number == 100) {
							System.out.println("Grade A++");
							System.out.println("eligible for MBA");
						}
					} else {
						if (number >= 75) {// false
							System.out.println("Grade B");
						} else {
							System.out.println("Grade C");
						}
					}
				} else {
					System.out.println("...invalid marks...");
				}

				System.out.println("---------");

				String browser = "edge";
				if (browser.equals("chrome")) {// F
					System.out.println("launch chrome");
				}
				if (browser.equals("firefox")) {// F
					System.out.println("launch firefox");
				}
				if (browser.equals("edge")) {// F
					System.out.println("launch edge");
				}
				if (browser.equals("safari")) {// F
					System.out.println("launch safari");
				} else {
					System.out.println("invalid browser..plz pass the right browser name...");


				}
	}
}



