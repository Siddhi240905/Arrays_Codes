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

		int oddSum = 1;
		int evenSum = 1;
		
		for(int i=0;i<arr.length;i++){
			if(i%2!=0){
				oddSum *= arr[i];
			}else{
				evenSum *= arr[i];
			}
		}
		System.out.println("Sum of products of odd and even indexed elements is : "+(oddSum + evenSum));
	}
}
