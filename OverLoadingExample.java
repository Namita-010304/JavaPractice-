package class_practice;

public class OverLoadingExample 
{
	public static void display(int i)
	{
		System.out.println("i am an int.");
	}
	public static void display(String i)
	{
		System.out.println("i am a string.");
	}
	public void display()
	{
		System.out.println("Default message by non static method. ");
	}
	public static void main(String []args)
	{
		OverLoadingExample oe = new OverLoadingExample();
		oe.display();
		
		display(1);
		display("Hello");
	}
}
