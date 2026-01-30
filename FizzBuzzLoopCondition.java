package class_practice;

import java.util.Scanner;

public class FizzBuzzLoopCondition {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		int n  = sc.nextInt();
		for(int i = 0 ; i < n ; i++)
		{
			if( i % 3 == 0 && i % 5 == 0)
				System.out.println("FizzBuzz"); 
			else if( i % 3 == 0 && i % 5 != 0)
				System.out.println("Fizz");
			else if( i % 3 != 0 && i %5 == 0)
				System.out.println("Buzz");
			//if( i % 3 != 0 && i % 5 != 0) 
			else 
				System.out.println(i);
		}
		sc.close();
	}	
}
