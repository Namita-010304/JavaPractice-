package class_practice;

public class DemoClass 
{
	DemoClass()
	{
		System.out.println("Contructor");
	}
	static {
		System.out.println("Static block 1 ");
	}
	static {
		System.out.println("Static block 2 ");
	}
	
	{ 
		System.out.println("Non Static block ");
	}
	public void display()
	{
		System.out.println("Non Static method. ");

	}
	public static void staticMethodOne()
	{
		System.out.println("Static method 1 ");
	}
	public static void staticMethodTwo()
	{
		System.out.println("Static method 2 ");
	}
	public static void main(String [] args)
	{
		DemoClass.staticMethodOne();
		DemoClass.staticMethodTwo();
		DemoClass d = new DemoClass();
		d.display();
	}
}
