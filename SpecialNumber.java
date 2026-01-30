package class_practice;

import java.util.Scanner;
public class SpecialNumber {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp = n;
		int sum=0;
		int product = 1; 
		while(n>0) 
		{
			int digit = n%10;
			sum += digit;
			product *= digit;  
			n=n/10;
		} 
		System.out.println("Sum of Digits is "+ sum);
		System.out.println("Product of Digits is "+ product);
		int total = sum + product;
		System.out.println(total);
		System.out.println(n);
		if(total==temp) 		 
			System.out.println("The given number " + temp + "is a special number");
		else  
			System.out.println( (sum+ product) + "does not match the original number.");
		sc.close(); 
	}
}
