package class_practice;

import java.util.Scanner;

public class OccurenceOfDigitInEveryElementORArray 
{
	

	public static int occurence(int n,int k) 
	{
		int cnt=0;
		while(n>0)
		{
			int digit = n%10;
			if(digit==k) cnt++;
			n=n/10;
		}
		return cnt;
		
	}
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size: ");
		int n = sc.nextInt();
		System.out.println("Enter arr elementts");
		double sum =0;
		int [] arr = new int[n];
		
		for( int i=0;i<n;i++) 
		{
			arr[i]=sc.nextInt();
		}
		
		System.out.println("k element ");
		int k = sc.nextInt();
		System.out.println("Answer");
		for( int i=0;i<n;i++)  
		{
			System.out.println(" Digit "+ k +" in " + arr[i] +" = "+ occurence(arr[i],k));
		}
		sc.close();
	}
}
