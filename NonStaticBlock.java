package class_practice;

public class NonStaticBlock 
{
	{
		System.out.println("new object created for this class ");
		//non static or instance initializer block 
		//inside class area w/o static keyword 
		//called when we create an object 
	}
	
	public static void main(String[]args)
	{
		System.out.println("main start");
		NonStaticBlock ref1= new NonStaticBlock();
		NonStaticBlock ref2= new NonStaticBlock();
  
		System.out.println("main end");

	}
}
