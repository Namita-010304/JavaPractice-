package class_practice;

import java.util.Scanner;

public class SmallestLargestDigit {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int smallest = n%10;
		int largest = 0;
		while(n>0)
		{
			int digit = n%10;
			if(digit<smallest)
				smallest = digit;
			if(digit > largest )
				largest = digit;
			n=n/10;
		} 
		System.out.println("Smallest Digit is "+smallest);
		System.out.println("Largest Digit is "+largest);
		sc.close();
	}
}
