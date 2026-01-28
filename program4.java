import java.io.*;
class ArraysDemo{
	public static void main(String[] args)throws IOException{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);

		System.out.println("Enter the size of array : ");
		int size = Integer.parseInt(br.readLine());
		
		int arr[] = new int[size];

		System.out.println("Enter the array elements : ");
		for(int i=0;i<arr.length;i++){
			arr[i] = Integer.parseInt(br.readLine());
		}
		int sum = 0;
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2!=0){
				sum += arr[i];
			}
		}
		System.out.println("Sum of odd elements : "+sum);
	}
}			
