package class_practice;

public class OverloadMainMethod {
	public static void main()
	{
		System.out.println("Hi overload 1 ");
		System.out.println("Heloooo overload 1 ");
	}
	public static String main(String str)
	{
		String str1 = str+"5"+str;
		System.out.println("Hi");
		System.out.println("Heloooo");
		return str1; 
	}
	public static void main(String[] args)
	{
		System.out.println("Hi");
		System.out.println("Heloooo");
	}
}
