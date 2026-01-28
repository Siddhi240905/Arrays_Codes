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

		for(int j=0;j<arr.length;j++){
			int sum = 0;
			for(int i=0;i<arr.length;i++){
				sum += arr[i][j];
			}
		System.out.println("Sum of column "+(j+1)+" = "+sum);
		}
	}
}
