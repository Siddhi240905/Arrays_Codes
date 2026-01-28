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

		System.out.println("The corner elements of array are : ");
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr.length;j++){
				if((i==0 && j==0) ||(i==0 && j==cols-1) ||(i==rows-1 && j==0) ||(i==rows-1 && j==cols-1) ){
					System.out.print(arr[i][j] +"\t");
				}
			}
		}
	}
}
