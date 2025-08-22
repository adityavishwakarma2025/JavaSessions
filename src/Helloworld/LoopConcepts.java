package Helloworld;

public class LoopConcepts {

	public static void main(String[] args) {

		// i++ ==> i = i + 1

		for (int i = 1; i <= 10; i++) {
			System.out.println(i); // 1 2 3 4 5 6 7 8 9 10
		}

		System.out.println("================================");
		// 10 9 8 7 6 5 4 3 2 1
		for (int i = 10; i >= 1; i--) {
			System.out.println(i);
		}

		for (;;) {
			System.out.println("Hello Java"); // It will go into infinite loop
			break;
		}

		System.out.println("================================");
		for (int g = 1; g <= 10; g++) {
			System.out.println(g);// 1 2 3 4 5 hello Selenium
			if (g % 5 == 0) {
				System.out.println("hello Selenium");
				break;
			}
		}

		System.out.println("================================");
		for (byte b = 1; b <= 5; b++) {
			System.out.println(b);
		}

		System.out.println("----char ASCII value-----");
		// a = 97
		// b = 98
		for (char ch = 'a'; ch <= 'z'; ch++) {
			System.out.println(ch + " = " + (int) ch);
		}

		System.out.println("-----double----");
		for (double d = 1.1; d <= 5.0; d++) {
			System.out.println(d);
		}

		System.out.println("============  While loop ===============");
		int w = 1;
		while (w <= 10) {
			System.out.println(w);
			w++;
		}
		System.out.println("Loop finished");

		while (true) {
			System.out.println("welcome to Hotel Taj");
			break;
		}
		System.out.println("----------");

		int p = 1;
		while (p <= 10) {
			System.out.println(p);// 12345
			if (p == 5) {// t
				System.out.println("hello selenium");
				break;
			}
			p++;// 5
		}
		System.out.println("----------");

		// odd/even:
		int t = 1;
		while (t <= 10) {
			if (t % 2 == 0) {
				System.out.println(t + " is an even number");
			} else {
				System.out.println(t + " is an odd number");
			}
			t++;
		}
		System.out.println("----- do-while loop   ----");

		int j = 1;
		do {
			System.out.println(j);
			j++;
		} while (j >= 10); // condition is false

	}

	}


