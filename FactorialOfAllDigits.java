package class_practice;

import java.util.Scanner;

public class FactorialOfAllDigits {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp = n;
		while(temp >0)
		{
			int digit = temp%10; 
			int fact =1;
			for(int i =1; i <= digit;i++)
			{
				fact = fact *i; 
			}
			System.out.println(fact + " is the factorial of the digit " + digit);
			temp=temp/10;  
		} 
		sc.close();
	}
}
