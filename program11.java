import java.util.*;
class ArraysDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array : ");

		int size = sc.nextInt();

		int count = 0;	
	
		int arr[] = new int[size];

		System.out.println("Enter the array elements : ");
		for(int i=0;i<arr.length;i++){
			arr[i] = sc.nextInt();
		}
		
		System.out.print("Even numbers are : ");
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2==0){
				System.out.print(arr[i]+" ");
				count++;
			}
		}
		System.out.println();
		System.out.println("Count of even numbers is : "+count);
	}
}
