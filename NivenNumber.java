package class_practice;

import java.util.Scanner;
public class NivenNumber {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		int n = number;
		int sum = 0;
		while(n>0)
		{
			int digit = n%10; 
			sum += digit; 
			n=n/10;
		} 
		if(sum!=0)
		{
			System.out.println( "org no. is "+ number + " quotient is " + number/sum);
			if(number%sum==0)
				System.out.println( number + " is a niven number.");
			else
				System.out.println(number + " is not a nien number.");
		}
		else 
			System.out.println("Sum of numbers is 0. not defined .");
 
			sc.close(); 
	}
}
