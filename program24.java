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


		for(int i=0;i<arr.length;i++){
			int sum = 0;
			for(int j=0;j<arr.length;j++){
				if(i%2==0){
					sum += arr[i][j];
				}
			}
			if(sum!=0){
				System.out.println("Sum of row "+(i+1)+" = "+sum);
			}
		}
	}
}
