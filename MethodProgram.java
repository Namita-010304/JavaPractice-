package class_practice;

import java.util.Scanner;

public class MethodProgram {
	
	public static int maxi(int a , int b ,int c)
	{
		int ans = a;
		if(a>b && a > c) ans = a;
		if(a<b && b > c) ans = b;
		if(c>b && a < c) ans = c;

		return ans;
	}
	public static int mini(int a , int b, int c)
	{
		int ans = a;
		if(a<b && a < c) ans = a;
		if(a>b && b < c) ans = b;
		if(c<b && a > c) ans = c;

		return ans;
	}
	public static void fibonacci(int n)
	{
		int a =0;
		int b= 1;
		for(int i=0;i<n;i++)
		{
			System.out.println(a);
			int c = a+b;
			a=b;
			b=c;	
		}
	}
	public static int isprime(int n)
	{
		for( int i=2;i<Math.sqrt(n);i++)
		{
			if(n%i==0)
				return 1;
		} 
		return 0;
	}
	
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print(" Enter value");
		int a = sc.nextInt();
		System.out.print(" Enter value");
		int b = sc.nextInt();
		System.out.print(" Enter value");
		int n = sc.nextInt();
		System.out.println(" a "+a+" b "+b+" n "+n);
		System.out.println("Maxi" +maxi(a,b,n)); 
		System.out.println("Mini"+mini(a,b,n));
		System.out.println("Prime or not"+isprime(a));
		System.out.println("Fibonacci Series");
		fibonacci(n);
		sc.close();
	} 
}
