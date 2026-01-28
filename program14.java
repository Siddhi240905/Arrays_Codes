import java.util.*;
class ArraysDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter the size of array : ");
		int size = sc.nextInt();

		int arr[] = new int[size];
		System.out.println("Enter the array elements : ");

		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}

		System.out.println("Enter the number to search in the array : ");
		int num = sc.nextInt();
		for(int i=0;i<arr.length;i++){
			if(arr[i]==num){
				System.out.println(num+" found at index "+i);
			}
		}
	}
}
