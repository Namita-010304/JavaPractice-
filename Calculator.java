package class_practice;

import java.util.Scanner;

public class Calculator {
	public static int add(int a , int b,int c )
	{
		return a+b+c;		
	}
	public static int subtract(int a , int b , int c ,int d )
	{
		return (a-b)-(c-d);		
	}
	public static int multiply(int a , int b, int c)
	{
		return a*b*c;		
	}
	public static int divide(int a , int b)
	{
		return a/b;		
	}
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int p = sc.nextInt();
		int q = sc.nextInt();
		System.out.println(add(n,m,p));
		System.out.println(subtract(n,m,p,q));
		System.out.println(multiply(n,m,p));
		System.out.println(divide(n,m));
		sc.close();
	}

}
