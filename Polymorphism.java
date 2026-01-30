package class_practice;
class FAther 
{ 
	int a = 20;
	static int b = 200;
	public static void test()
	{
		System.out.println("Father test"); 

	}
	public static void demo(int a ) 
	{
		System.out.println("Father demo ");

	}
	
}
class SOnn extends FAther
{
	int a = 10;
	static int b = 100;
	public static void test()
	{
//		@Override for non static methods 
		
		System.out.println("son  test");

	}
	public static void demo(int a )  
	{
		System.out.println("son demo");

	}
	
}

public class Polymorphism 
{
	public static void main(String [] args) 
	{
		System.out.println("main start");
		System.out.println("Father obj stored in father ref var");
		
		FAther ref = new FAther();
		System.out.println(ref.a);
		System.out.println(ref.b);
		ref.test();
		ref.demo(0); 
		
		SOnn ref2 = new SOnn();
		System.out.println(ref2.a);
		System.out.println(ref2.b);
		ref2.test();
		ref2.demo(0); 
		
		//upcasting                          //if method is non static we will see
		FAther ref3 = new SOnn();
		System.out.println(ref3.a);             //son class 
		System.out.println(ref3.b);                 //son class 
		ref3.test();
		ref3.demo(0);
		 
		//downcasting 
		SOnn ref4  = (SOnn) ref3; 
		System.out.println(ref4.a);
		System.out.println(ref4.b);
		ref4.test();
		ref4.demo(0);
		
	}
}
