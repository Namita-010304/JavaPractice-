package class_practice;

import java.util.Scanner;

public class PrimeDigit {
	public static boolean isprime(int n)
	{
		int cnt = 0;
		for(int i =1 ; i<=n ; i++)
		{
			if(n%i==0)
				cnt++;
		}
		if(cnt==2) return true;
		else return false; 
	}
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		while(n>0)
		{
			int digit = n%10;
			if(isprime(digit)) 
				System.out.println(digit);
			n=n/10;
		} 
		sc.close();
	}
	
}
