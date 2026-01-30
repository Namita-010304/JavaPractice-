package class_practice;

public class Objectss 
{
	int x; //non static or instance
	int y;
	public void initialize(int x,int y)
	{
		this.x= x ; 
		this.y=y;  
	}
	public void update(int x )
	{
		 int y = 10;
		 this.x = x ; // i chamged x 
		 this.y = this.y + 5;
		System.out.println("y: "+y);
		System.out.println("this wala y: "+ this.y);
		display();
	}
	public void display()
	{
		System.out.println("x: "+x);
		System.out.println("y: "+y);
	}
	
	public static void main(String [] args)
	{
		Objectss obj = new Objectss();
		
		obj.initialize(10,20);
		obj.update(50);
	}
}
