package class_practice;

import java.util.Scanner;

public class PrimeInGivenRange 
{
	public static void main(String [] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("printing prime numbers ina  given range");
		for(int i = 20 ; i >= 1 ; i--) 
		{
			int cnt = 0 ; 
			for(int j = 1 ; j <= i ; j++)
			{
				if(i%j==0) cnt++; 
			}
			if(cnt == 2) System.out.println(i);
		}
		System.out.println("printing prime numbers for a number of your choice");
		int n = sc.nextInt(); 
		int count=0;
		for( int i=1;i<=n;i++)
		{
			if(n%i==0)
				count++;
		}
		System.out.println("number of prime numbers are: " + count);
		sc.close();
	}	
	
}
