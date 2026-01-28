import java.io.*;
class ArraysDemo{
	public static void main(String[] args)throws IOException{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);

		System.out.println("Enter the total number of contact numbers : ");
		int size = Integer.parseInt(br.readLine());

		int arr[] = new int[size];
		System.out.println("Enter the contact numbers : ");
		for(int i=0;i<arr.length;i++){
			arr[i] = Integer.parseInt(br.readLine());
		}
		System.out.println("Enter the contact number to search : ");
		int num = Integer.parseInt(br.readLine());

		boolean flag = false;
		for(int i=0;i<arr.length;i++){
			if(num == arr[i]){
				System.out.println("Contact Number found at "+i);
				flag = true;
			}
		}
		if(flag==false){
			System.out.println("Contact number not found");
		}
	}
}
