package class_practice;
//execute instance init block and non static method before main method 

public class InstanceInitializerQs 
{
	static{ 		//static block executed first 
		System.out.println("Hello i am static block. I am Loaded first");
		InstanceInitializerQs obj = new InstanceInitializerQs();
	}
	 {		 //non static block
		System.out.println("Hi i am in a non static block");
		test(); 
	}
	public void test(){		 //non static method 
		System.out.println("Hi i am in a non static method");
	}
	public static void main(String[]args)
	{   						//static context -> class static area 
		System.out.println("main method start");
		System.out.println("main method end");
	}
}
