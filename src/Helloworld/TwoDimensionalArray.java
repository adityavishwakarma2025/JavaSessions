package Helloworld;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		// Multidimensional array declaration
		int[][] arr;

		// Initializing the size of row and column respectively
		arr = new int[1][3];

		// Initializing the values
		arr[0][0] = 3;
		arr[0][1] = 5;
		arr[0][2] = 7;
//				arr[0][3] = 10;  // ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3

		// Display the values using index
		System.out.println("arr[0][0] = " + arr[0][0]);
		System.out.println("arr[0][1] = " + arr[0][1]);
		System.out.println("arr[0][2] = " + arr[0][2]);

			int arr1[][] = new int[2][3];
			arr1[0][0] = 3;
			arr1[0][1] = 5;
			arr1[0][2] = 7;
			arr1[1][0] = 6;
			arr1[1][1] = 5;
			arr1[1][2] = 8;
			
			System.out.println("arr[0][0] = " + arr1[0][0]);
			System.out.println("arr[0][1] = " + arr1[0][1]);
			System.out.println("arr[0][2] = " + arr1[0][2]);
			System.out.println("arr[1][0] = " + arr1[1][0]);
			System.out.println("arr[1][1] = " + arr1[1][1]);
			System.out.println("arr[1][2] = " + arr1[1][2]);


	//	int[][] arr1 = { { 1, 2 }, { 3, 4 } };
//		System.out.println(arr1.length);

		// Printing the Array
//		for (int i = 0; i < arr1.length; i++) {
//			for (int j = 0; j < arr1.length; j++)
//				System.out.print(arr1[i][j] + " ");
//			System.out.println();
//		}
		
		int[][] arr2 = { { 1, 2}, { 3, 4} };
		for (int i = 0; i < arr2.length; i++) {
			for (int j = 0; j < arr2.length; j++)
				System.out.print(arr2[i][j] + " ");
			System.out.println();
		}
	}
}
