package class_practice;
//obj is supermost class i java clases  
class Father
{					//on its own super() calling statement 
	 static int a = 10;
	 static 
	 {
			System.out.println("SIB father class");
	 }
	
	 
	public static void test() 
	{
		System.out.println("Father class static method");
	}
}
class Son extends Father  //jvm calls father on its own super() 
{
	static int b = 20;
	static {
		System.out.println("SIB son class");
	}
	
	public static void demo()
	{
		System.out.println("Son class static method");
	}
}
public class inheritance {
	static {
		System.out.println("SIB driver class");
	}
	public static void main(String [] args)
	{
		System.out.println("Main start");
		Son ref1 = new Son();
		//1st scenario
//		System.out.println(ref1.a); //SIB father class
									//SIB son class
//		ref1.test();  
//		System.out.println(ref1.b);
//		ref1.demo();
		//sec scenario 
		System.out.println(Son.a);
		System.out.println(Son.b);
		Son.demo(); 
		System.out.println(Father.a);
		Father.test();
		 
		System.out.println("Main end");
	}
}
