package class_practice;
//copy constr 
public class P3 {
	int id ;
	String name;
	public P3(int id , String name)
	{
		this.id = id;
		this.name= name;
	}
	public P3(P3 obj) 
	{
	this.id = obj.id;
	this.name=obj.name;
	}
	public static void main (String [] args)
	{
		System.out.println("Main start");
		P3 obj1 = new P3(1, "Namita");
		System.out.println(obj1.id + " " + obj1.name);
		System.out.println("After copy constructor");
		P3 obj2 = new P3(obj1);
		System.out.println(obj2.id + " " + obj2.name); 
		System.out.println("Main end");
	}
}
