package class_practice;
import java.util.Scanner;
public class MethodOverloading {
	public static int subtract(int a,int b)
	{
		return a-b;
	}
	public static int subtract(int a,int b,int c)
	{
		return (a-b)-c;
	}
	public static int subtract(int a,int b , int c, int d)
	{
		return (a-b)-(c-d);
	}
	public static int subtract(int a,int b, int c , int d , int e)
	{
		return (a-b)-(c-d)-e;
	}
	public static int multiply(int a,int b)
	{
		return a*b;
	}
	public static int multiply(int a,int b,int c)
	{
		return (a*b)*c;
	}
	public static int multiply(int a,int b , int c, int d)
	{
		return (a*b)*(c*d);
	}
	public static int multiply(int a,int b , int c, int d,int e)
	{
		return (a*b)*(c*d)*e; 
	}
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		int e = sc.nextInt();
		System.out.println(subtract(a,b));
		System.out.println(subtract(a,b,c));
		System.out.println(subtract(a,b,c,d,e));
		System.out.println(multiply(a,b));
		System.out.println(multiply(a,b,c));
		System.out.println(multiply(a,b,c,d,e)); 
		
		sc.close();
	}
}
