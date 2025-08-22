package ClassAndObjesct;

public class CallByValueExample {

	public static void modifyValue(int x) { // 8
		x = x + 10;  // 8 + 10 = 18
		System.out.println("Inside method: x = " + x); // 18
	}

	public static void main(String[] args) {
		
//		modifyValue(5);

		int num = 8;
		modifyValue(num);
		System.out.println("After method call: num = " + num); // 8
		
	}

}
