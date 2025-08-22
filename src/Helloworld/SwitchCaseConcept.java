package Helloworld;

public class SwitchCaseConcept {

	public static void main(String[] args) {
		String browser = " Chrome ";

		switch (browser.toLowerCase().trim()) {
		case "chrome":
			System.out.println("launch chrome");
			break;
		case "firefox":
			System.out.println("launch firefox");
			break;
		case "edge":
			System.out.println("launch edge");
			break;
		case "safari":
			System.out.println("launch safari");
			break;
		default:
			System.out.println("invalid browser..plz pass the right browser name...");
			break;
		}
		
		System.out.println("==============================");
		// int
				int marks = 10;
				switch (marks) {
				case 90:
					System.out.println("90");
					break;
				default:
					System.out.println("invalid marks");
					break;
				}
				// byte, short
				short number = 10;
				switch (number) {
				case 10:
					break;
				default:
					break;
				}

				System.out.println("==============================");

		char alpha = 'a';

		System.out.println(String.valueOf(alpha).toLowerCase());// '$'-->"$"-->"$"

		switch (String.valueOf(alpha).toLowerCase()) { // 'A'-->"A"-->"a"
		case "a":
			System.out.println(alpha + " is vowel");
			break;
		case "e":
			System.out.println(alpha + " is vowel");
			break;
		case "i":
			System.out.println(alpha + " is vowel");
			break;
		case "o":
			System.out.println(alpha + " is vowel");
			break;
		case "u":
			System.out.println(alpha + " is vowel");
			break;
		default:
			System.out.println(alpha + " is a consonant");
			break;
		}


	}

}
