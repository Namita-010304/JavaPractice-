package class_practice;
//obj is supermost class i java clases  
class Father1
{					//on its own super() calling statement 
	int a = 10;
	  
	 {
		System.out.println("IIB father class");
	 }
	
	 public Father1()
	 {
		 System.out.println("Father constr");
	 }
	public static void test() 
	{
		System.out.println("Father class static method");
	}
}
class Son1 extends Father1  //jvm calls father on its own super() 
{
	 int b = 20;
	 {
		System.out.println("IIB son class");
	}
	public Son1()
	 {
		 System.out.println("Son  constr");
	 }
	public static void demo() 
	{
		System.out.println("Son class static method");
	}
}
public class inherritance { 
	public static void main(String [] args)
	{ 
		System.out.println("Main start");
		Son1 ref2 = new Son1(); 
		System.out.println("Main end");   
	}
}
