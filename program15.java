import java.util.*;
class ArraysDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array : ");
		int size = sc.nextInt();

		int sum = 0;

		int arr[] = new int[size];
		System.out.println("Enter the array elements : ");

		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}

		for(int i=0;i<arr.length;i++){
			if(i%2==1){
				sum += arr[i];
			}
		}
		System.out.println("Sum of odd indexed elements is : "+sum);
	}
}
