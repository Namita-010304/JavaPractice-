package class_practice;
class Per
{
	public void hello()
	{
		System.out.println("O");
	}
}
class Stu extends Per
{
	public void hi()
	{
	System.out.println("B");
	}
}
class Teacher extends Per
{
	public void hihihi()
	{
	System.out.println("C"); 
	}
}
interface Sports 
{
	public void play();
}
interface Cultural
{
	public void perform();
}
class CollegeStudent extends Stu implements Sports, Cultural
{
	@Override 
	public void play() 
	{
		System.out.println("Overridden play ");
	}
	public void perform()
	{
		System.out.println("Overridden perform "); 
	}
}
public class Multipleinheritance {
	public static void main(String [] args)
	{
		CollegeStudent cg = new CollegeStudent();
		cg.play();
		cg.perform();
	}
}
