package class_practice;

public class P1 {
	
		int id ;
		String name;
		double sal;
		public P1()
		{
			this.id = 101;
			this.name= "unknown";
			this.sal= 00.0;
		}
		public P1(int id )
		{
			this();   // using this we have made all those default values 
			this.id = id;
		}
		public P1( String name)
		{
			this();
			this.name= name;
		}
		public P1(double sal)
		{
			this();
			this.sal =sal;
		}
		public P1(int id , String name , double sal)
		{
			this.id = id;
			this.name= name;
			this.sal = sal; 
		}
		public P1(P1 obj) 
		{
		this.id = obj.id;
		this.name=obj.name;
		}
		public static void main (String [] args)
		{
			System.out.println("Main start");
			P1 obj1 = new P1(1); 
			System.out.println(obj1.id + " " + obj1.name + " " + obj1.sal); 
//			System.out.println("After copy constructor");
			P1 obj2 = new P1(12,"Rohit",2000); 
			System.out.println(obj2.id + " " + obj2.name + " " + obj2.sal); 
			System.out.println("Main end"); 
		}
	}


