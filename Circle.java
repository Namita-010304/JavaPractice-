package class_practice;

public class Circle {
	
	private double r;
	
	public double getter()
	{
		return r;
	}
	public void setter(double r)
	{
		if(r>0) 
			this.r = r;
		else 
			System.out.println("Radius must be positive");
	}
	public double calculateArea()
	{
		return 3.14*r*r; 
	}
	public double calculatePerimeter()
	{
		return 3.14 * r*2;
	}
	public static void main(String []args)
	{
		Circle c = new Circle();
		c.setter(7);
		System.out.println("Radius: "+ c.getter());
		System.out.println(c.calculateArea());
		System.out.println(c.calculatePerimeter()); 

	}
}
