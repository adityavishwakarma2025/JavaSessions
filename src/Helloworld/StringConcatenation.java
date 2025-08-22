package Helloworld;

public class StringConcatenation {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		System.out.println("the value of a is :" + a);
		System.out.println("the value of b is :" + b);
		System.out.println("the sum is : " + (a + b));
		double c = 12.33;
		double d = 12.44;
		String x = "hello";
		String y = "world";
		// helloworld989930
		char ch = 'a';
		char th = 'b';
		System.out.println(ch + th);// 97+98=195
		char yh = 99;// c
		System.out.println(x + y + (byte) th + (byte) yh + (a + b));// helloworld989930
		System.out.println(a + b);
		System.out.println(x + y);// helloworld
		System.out.println(x + a);// hello10
		System.out.println(a + b + x + y);// 30helloworld
		System.out.println(x + y + a + b);// helloworld1020
		System.out.println(x + y + (a + b));// helloworld30
		System.out.println(a + b + x + y + a + b);// 30helloworld1020
		System.out.println(c + d + x + y);// 24.77helloworld
		System.out.println("------");
		System.out.println(x + y + c + d);// helloworld12.3312.44
		System.out.println("------");
		System.out.println(x + y + c + d + a + b);// helloworld12.3312.441020
		System.out.println(a + b + c + d + x + y + a + b);// 54.77helloworld1020
		System.out.println(ch + th + x + y);// 195helloworld
		System.out.println(x + y + ch + th + a + b);// helloworldab1020
		System.out.println(x + y + (ch + th) + a + b);// helloworld1951020
		System.out.println(x + y + (ch + th + a + b));// helloworld225
		System.out.println(a + b + yh);// 30+99=129
		System.out.println(ch + th + yh);// 294
		System.out.println(ch + th + yh + x);// 294hello
		char jeevanesh= 100;// 979899100
		System.out.println(jeevanesh);// d
		System.out.println(x + y + b / a);// helloworld2
	}



	}


