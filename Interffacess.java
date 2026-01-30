package class_practice;
interface F
{
	static int a = 10;// final static int a = 10
	int b = 20; //  final static int b = 20
	
	abstract public void test();
//	public static void test() 
//	{
//		System.out.println("static method");
//	} 
	abstract public int add(int a , int b );
}
interface M
{
	abstract public void testing();
	abstract public double add(int a , int b,int c);	 
}
class S implements F,M 
{
	@Override 
	public void test()
	{
		System.out.println("Hi helo m hu test method");
	}
	public void testing()
	{
		System.out.println("Hi bhooott");
	}
	public int add(int a , int b)
	{
		return a+b;
	}
	public double add(int a, int b , int c)
	{
		return a+b+c; 
	}
}
public class Interffacess {
	public static void main(String [] args)
	{
		F fd = new S();
	    fd.test(); 
	    M md = new S();
	    md.testing();
		S sd = new S();
		sd.test();
		System.out.println(sd.add(12,8, 2));
		System.out.println(sd.add(12,2)); 
		
		
		//  F ref = new F();  //CTE Cannot instantiate the type Father
		F ref = new S(); 
		ref.test(); 
		System.out.println(F.a); //final static var 
		System.out.println(F.b); // final static var 
		
//		ref.test(); CTE This static method of interface Father can only be accessed as Father.test
//		F.test(); //static void test ko call krne ke liye using classname 

	}
}
