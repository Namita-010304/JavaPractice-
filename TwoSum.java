package class_practice;

import java.util.Scanner;

public class TwoSum {
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size: ");
		int n = sc.nextInt();
		System.out.println("Enter arr elementts");

		int [] arr = new int[n];
		for( int i=0;i<n;i++) 
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter target");
		int target = sc.nextInt();
		for( int i=0;i<n;i++)
		{
			for( int j=i;j<n;j++) {
				if(arr[i]+arr[j]==target)
					System.out.println("[" + i + "," +j +"]" );
			}
		}
		sc.close();
	}
}
