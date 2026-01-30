package class_practice;

import java.util.Scanner;

public class SecondLargestSmallestDigit {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt(); 
		int smallest = 9, secondsmallest = 9 ;
		int largest = 0 , secondlargest = 0 ; 
		while(n>0)
		{ 
	 		int digit = n%10;
			if(digit < smallest) 
 			{
 				secondsmallest = smallest;			
 				smallest = digit; 
 			}
	 		else if(digit > smallest && digit < secondsmallest)
 				secondsmallest = digit; 
 			if(digit > largest )
			{ 
 				secondlargest = largest;
	 			largest = digit;
			} 
 			else if( secondlargest < digit && digit < largest)
 				secondlargest = digit;
			n=n/10; 
 		} 
 		System.out.println("Smallest Digit is " + smallest + " and Second smallest is: " + secondsmallest);
 		System.out.println("Largest Digit is "+largest + " and Second largest is: " + secondlargest);
 		sc.close();
 	}
} 
 