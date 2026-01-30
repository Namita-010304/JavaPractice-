package class_practice;

import java.util.Scanner;

public class LeadersofArray {
	public static void main(String []args)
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
		
		System.out.println("Leader elements are:");

		for( int i=0;i<n;i++)  
		{
			boolean isleader = true;
			for( int j=i;j<n;j++)  
			{
				if(arr[i]<arr[j]) 
				{
					isleader=false;
					break;
				}
			}
			if(isleader)
				System.out.println(arr[i]);
		}
		sc.close();
	}
}
