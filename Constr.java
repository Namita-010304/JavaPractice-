package class_practice;

public class Constr {
	int id;
	String name;
	double percentage;
	static String collegeName; 
	public Constr()
	{
		id = 1 ;
		percentage = 01.0; 
		name = "abc"; 
		collegeName = "Lovely Professional University";
	}
	public Constr(int id)
	{
		this();
		this.id = id;
	}
	public Constr(String name)
	{
		this();
		this.name = name;
	}
	public Constr(double percentage)
	{
		this();
		this.percentage = percentage;
	}
	public Constr(int id, String name)
	{
		this.id = id;
		this.name = name;
	}
	public Constr(int id,double percentage)
	{
		this();
		this.id = id;
		this.percentage = percentage;
	}
	public Constr(double precentage , String name)
	{
		this();
		this.percentage = percentage;
		this.name = name;
	}
	public Constr(int id , double percentage,String name)
	{
		this();
		this.id = id;
		this.name = name;
		this.percentage = percentage;
	} 
	
	
	public static void printdetails(Constr s)
	{
		System.out.println("Id : "+ s.id);
		System.out.println("Name: "+ s.name); 
		System.out.println("Percentage: "+ s.percentage);
		System.out.println("College name: " + collegeName); 
	}
	
	public static void main(String[]args)
	{
		Constr obj1 = new Constr();
		printdetails(obj1);
		Constr obj2 = new Constr(10); 
		printdetails(obj2);
		Constr obj3 = new Constr(90.0);
		printdetails(obj3);
		Constr obj4 = new Constr(11,"Rohit");
		printdetails(obj4);
		Constr obj5 = new Constr(12,90.0);
		printdetails(obj5);
		Constr obj6 = new Constr(70.0,"Sharma");
		printdetails(obj6);
		Constr obj7 = new Constr(1,65.0,"Shan");
		printdetails(obj7);
		
	}

}
