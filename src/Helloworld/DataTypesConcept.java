package Helloworld;

public class DataTypesConcept {

	public static void main(String[] args) {
		// Primitive data types : boolean, char, byte, short, int, long, float, and double
		// non-primitive data types: String, Array, Class, Object
		
		byte a = 20;  // -128 to 127
		// 2^8 = 256 ===> -128 to 127
		
		byte b = 127;
		System.out.println(b);
		System.out.println(a);
		
		// short = 2 bytes = 16 bits
		// 2^16 = 65536
		
		short sh = 560;
		System.out.println(sh);
		
		int num = 5000;
		System.out.println(num);
		
		long bank_acc = 52656578795465001l;
		System.out.println(bank_acc);
		
		float fl = 26878768686877556476787687628320868685.5f;
		System.out.println(fl);
		
		double dl = 65767676000000000000000000000000000000000000000000000000000000000008688.507686878979879879798798798798798798700000000000000000000000000000000000000000000;
		System.out.println(dl);
		
		char ch = 'a';
		System.out.println(ch);
		
		char ch1 = '\u0062';  // unicode value
		System.out.println(ch1);
		
		
		boolean isSelected = false;
		System.out.println(isSelected);	
	}



	}


