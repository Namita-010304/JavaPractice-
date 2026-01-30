package class_practice;

import java.util.Scanner;
public class Array {
	public static boolean isprime(int num)
	{
		for(int i =2;i<Math.sqrt(num);i++)
		{
			if(num%i==0) 
				return false;
		}
		return true; 
	}
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		int[]arr= {10,2,3,40,5,60,70,80,90,100};
		int n = arr.length;
		int sum = 0 , product =1;
		int smallest = arr[0] ,secondsmallest=arr[0] ,secondlargest=0, largest =0;
		for(int i =0;i<n;i++)
		{
			sum+=arr[i]; 
			product *= arr[i];
			//if(arr[i]%2==0) 
			if(isprime(arr[i])) 
				System.out.println(arr[i] + " is prime.");	
			if(arr[i]<smallest) 
			{
				secondsmallest = smallest;
				smallest = arr[i];
			}
			else if(smallest > arr[i] && secondsmallest >arr[i])
			{
				secondsmallest = arr[i];
			}
			if(arr[i]>largest) 
			{
				secondlargest = largest ;
				largest = arr[i];
			}
			else if(largest > arr[i] && secondlargest > arr[i])
			{
				secondlargest = arr[i];
			}
		}
		System.out.println(" Product is" + product + " Sum is"+sum);
		System.out.println("Largest is " + largest + "Smallest is " + smallest);
		System.out.println("Second Largest is " + secondlargest + "Second Smallest is " + secondsmallest);

	}
} 
