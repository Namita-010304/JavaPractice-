package class_practice;
class Vehicle
{
	public void speedUp(int i)
	{
		System.out.println("Hello i am vehicle ");
	}
}
class Care extends Vehicle
{
	@Override
 	public void speedUp(int i)
	{
		System.out.println("Hello i am car");
	}
}
class Bicycle extends Vehicle 
{
	@Override
	public void speedUp(int i)
	{
		System.out.println("Hello i am bicycle");
	}
}
public class Inheri {
	public static void main(String [] args)
	{
		Vehicle car = new Care();
		car.speedUp(0);
		Bicycle b = new Bicycle();
		b.speedUp(0);
	}
}
