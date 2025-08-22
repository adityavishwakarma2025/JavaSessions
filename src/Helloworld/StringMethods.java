package Helloworld;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {

		String msg = "hi this is my java code and i am so happy";
		System.out.println(msg.length()); // 41

		int len = msg.length(); // 41
		int li = 0; // 0
		int hi = len - 1; // 40

		// charAt
		System.out.println(msg.charAt(li)); // h
		System.out.println(msg.charAt(hi)); // y

		System.out.println(msg.charAt(3)); // t
		System.out.println(msg.charAt(2));
		
		// indexOf
		System.out.println(msg.indexOf('h')); // 0
		System.out.println(msg.indexOf('i')); // 1 ==> first occurrence of char i

		System.out.println(msg.indexOf('i', msg.indexOf('i') + 1));// 2nd occurrence of i: 5

		System.out.println(msg.indexOf('i', msg.indexOf('i', msg.indexOf('i') + 1) + 1));// 3rd occurrence of i

		System.out.println(msg.indexOf("java")); // 14
		System.out.println(msg.indexOf("jeevanesh")); // -1
		System.out.println(msg.indexOf('z')); // -1

		String mesg = "welcome admin";
		if (mesg.indexOf("admin") == 8) {// 8>=0 T
			System.out.println("mesg is valid -- pass");
		} else {
			System.out.println("inlvalid mesg -- fail");
		}

		// trim:
		String test = "   hello world   ";
		System.out.println(test.trim()); // hello world
		// LC/UC:
		String un = "jeevanesh";
		System.out.println(un.toUpperCase()); // JEEVANESH
		System.out.println(un.toLowerCase()); // jeevanesh

		// replace:
		String dob = "12-08-1990";
		System.out.println(dob.replace("-", "/")); // 12/08/1990
		String rest = "  hello world  ";
		System.out.println(rest.replace(" ", "")); // helloworld

		String mg = "hi this is my java code and i am so happy";
		System.out.println(mg.replace("java", "Cypress"));

		// equals:
		String t1 = "hello selenium";
		String t2 = "hello Selenium";
		System.out.println(t1.equals(t2));// false
		System.out.println(t1.equalsIgnoreCase(t2));// true

		// contains:
		String tg = "hi this is my Cypress code and i am so happy";
		System.out.println(tg.contains("java"));

		String messg = "welcome admin";
		if (messg.contains("admin")) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}

		// substring:
		String orderMesg = "my order id is 12345";
		System.out.println(orderMesg.substring(6));
		System.out.println(orderMesg.substring(0, 10));

		// split:
		String s[] = orderMesg.split(" ");
		
		System.out.println(s[0]);
		System.out.println(s[3]);
		
		System.out.println(Arrays.toString(s));
	}
	}

