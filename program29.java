import java.util.*;
class ArraysDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the rows : ");
		int rows = sc.nextInt();

		System.out.println("Enter the columns : ");
		int cols = sc.nextInt();

		int arr[][] = new int[rows][cols];

		System.out.println("Enter the array elements : ");
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr.length;j++){
				arr[i][j] = sc.nextInt();
			}	
		}

		int prod1 = 0;
		int prod2 = 0;
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr.length;j++){
				if(i==j){
					prod1 += arr[i][j];
				}
			}
		}
		for(int i=0;i<arr.length;i++){
			int j = arr.length;
			prod2 += arr[i][arr.length - 1 - i];
		}
		System.out.println("Product of the sum of the primary and secondary diagonals is : "+(prod1*prod2));
	}
}
