import java.io.*;
class ArraysDemo{
	public static void main(String[] args)throws IOException{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);

		System.out.println("Enter the count of employees : ");
		int size = Integer.parseInt(br.readLine());

		int emp[] = new int[size];

		System.out.println("Enter the age of employees : ");
		for(int i=0;i<emp.length;i++){
			emp[i] = Integer.parseInt(br.readLine());
		}
		
		System.out.println("Employee ages are : ");
		for(int i=0;i<emp.length;i++){
			System.out.print(emp[i]+" ");
		}
	}
}
