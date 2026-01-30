package class_practice;
import java.util.Scanner;

public class TellWhichnumber {
	public static boolean isprime(int n)
	{
		 for( int i =2; i<Math.sqrt(n);i++)
		 {
			 if(n%i==0) return false;
		 }
		 return true; 
	}
	public static int reverseNumber(int n)
	{
		int rev = 0;
		while(n>0)
		{
			int d = n%10;
			rev = rev*10+d;
			n=n/10;
		}
		return rev;
	}
	public static boolean isPalindrome(int n)
	{
		int rev = 0, v=n;
		while(n>0)
		{
			int d = n%10;
			rev = rev*10+d;
			n=n/10;
		}
		return (rev==v);
	}
	public static boolean isStrongNumber(int n)
	{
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
			temp=temp/10;  
		}  
		if(sum==n) 
			return true;
		else  
			return false;
	}
	public static int countPrimeDigits(int n)
	{
		
		int cnt=0;
		while(n>0)
		{
			int d = n%10;
			if(isprime(d)) cnt++;
			n=n/10;
		}
		
		return cnt;
	}
	public static void numberReport(int n)
	{
		System.out.println(reverseNumber(n));
		System.out.println(isPalindrome(n));
		System.out.println(isStrongNumber(n));
		System.out.println(countPrimeDigits(n));
		
	}
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		numberReport(n);
		sc.close(); 
	}
}
