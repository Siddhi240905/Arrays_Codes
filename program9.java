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
	
		for(int i=0;i<arr.length;i++){
			if(i%2!=0){
				System.out.println(arr[i]+" is an odd indexed element");
			}
		}
	}
}
