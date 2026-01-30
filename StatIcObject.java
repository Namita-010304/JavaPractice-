package class_practice;
//wajp to create a static method and return an address of an object
public class StatIcObject {
	StatIcObject hi() 
	{
		return this; 
	}
	
	public static void main(String [] args)
	{ 
		StatIcObject a = new StatIcObject();
		System.out.println(a.hi()); 
	} 
}
