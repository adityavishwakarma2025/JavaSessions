package Helloworld;

import java.util.Arrays;

public class ArraysConcept {

	public static void main(String[] args) {
//		int num1 = 10;
//		int num2 = 20;
//		int num3 = 30;
//		int num4 = 40;
//		int num5 = 50;
		
		int numbers[] = {10, 20, 30, 40, 50};
		System.out.println(numbers[0]); // 10
		System.out.println(numbers[3]); // 40
		System.out.println(numbers[4]);  // 50
		
		System.out.println("Size of array is: " + numbers.length);  // 5
		
//		System.out.println(numbers[5]);  // ArrayIndexOutOfBoundsException
		
		String names[] = {"Aditya", "Mahesh", "Swati", "Parag"};
		System.out.println(names[3]); // Parag
		
		int arr[] = new int[4]; // 0-3; li=0; hi=3; l=4
//		i[-1] = 500;//AIOB
		arr[0] = 100;
		arr[1] = 200;
		arr[2] = 300;
		arr[3] = 400;
//		i[4] = 500;//AIOB
		
		// Returns a string representation of the contents of the specified array
		System.out.println(Arrays.toString(arr));
		
		System.out.println("size of array: " + arr.length);
		
		// iterate the array
		System.out.println("=======  Print array elements =======");
		for(int e=0; e < numbers.length; e++) {
			System.out.println(numbers[e]);
		}
		
		
		System.out.println("=======  Print array elements by for-each loop =======");
		for(int x: numbers) {
			System.out.println(x);
		}		
	}

	}


