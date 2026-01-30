package class_practice;

import java.util.Scanner;

public class StrongNumber 
{
		public static void main(String [] args)
		{
			Scanner sc = new Scanner(System.in);
			int n = sc.nextInt();
			int temp = n;
			int sum = 0;
			
			while(temp >0)
			{
				int digit = temp%10; 
				int fact =1;
				for(int i =1; i <= digit;i++)
				{
					fact = fact *i; 
				} 
				sum += fact;
				System.out.println(fact + " is the factorial of the digit " + digit);
				temp=temp/10;  
			}  
			System.out.println( sum + " is sum of the factorial of all the digits.");
			if(sum==n) 
				System.out.println( sum + " is a strong number.");
			else  
				System.out.println( sum + " is not a strong number.");
			sc.close(); 
		}
	}
