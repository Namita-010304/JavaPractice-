package class_practice;

import java.util.Scanner;

public class ElementEqualsAverage {
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size: ");
		int n = sc.nextInt();
		int cnt=0;
		System.out.println("Enter arr elementts");
		int sum =0;
		int [] arr = new int[n];
		for( int i=0;i<n;i++) 
		{
			arr[i]=sc.nextInt();
		}
		for( int i=0;i<n;i++) 
		{
			sum += arr[i];
		}
		int avg = sum/n;
		for( int i=0;i<n;i++)  
		{
			if(avg==arr[i])
				cnt++;
		}
		System.out.println(cnt + " times occur krega " + avg);
		
		sc.close();
	}
}
