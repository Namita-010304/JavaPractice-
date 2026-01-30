package class_practice;

// default constr added by jvm if user has not written any 
//after obj creation  -> non static block   ->constructor called 
public class Constructors 
{
	{
		System.out.println("Non static block");
	}
	public Constructors()
	{
		System.out.println("I am constructor");
	} 
	public static void main(String []args)
	{
		System.out.println("Main start");

		Constructors x = new Constructors();
		System.out.println("main end ");

	}
}
