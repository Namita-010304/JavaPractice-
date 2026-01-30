package class_practice;

import java.util.Scanner;

public class ReverseEachEleemtn 
{


	public static int reverse(int n) 
	{
		int rev=0;
		while(n>0)
		{
			int digit = n%10;
			rev = rev *10+digit;
			n=n/10;
		}
		return rev;
		
	}
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size: ");
		int n = sc.nextInt();
		System.out.println("Enter arr elementts");
		double sum =0;
		int [] arr = new int[n];
		int [] reversedarray = new int[n];
		for( int i=0;i<n;i++) 
		{
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Answer");
		for( int i=0;i<n;i++)  
		{
			System.out.println(" Digit " +" in reverse of " + arr[i] +" = "+ reverse(arr[i]));
			reversedarray[i] = reverse(arr[i]);
		}
		sc.close();
	}
}
