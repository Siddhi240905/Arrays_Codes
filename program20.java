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

		int numMax = arr[0];
		int pos = 0;
		for(int i=0;i<arr.length;i++){
			if(arr[i] > numMax){
				numMax = arr[i];
				pos++;
			}
		}
		System.out.println("Maximum number in the array is found at pos "+pos+" is "+numMax);
	}
}
