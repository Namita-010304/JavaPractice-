package class_practice;

public class StaticInNonStatic {
	static int a=10;
	public void test()
	{
		System.out.println("test start");
		System.out.println("directly"+a);
		System.out.println("help of classname" + StaticInNonStatic.a);
		System.out.println("with help of thiss "+this.a);
		System.out.println("test end");
	}
	public static void main(String[]args)
	{
		System.out.println("Main start");
		StaticInNonStatic ref1 = new StaticInNonStatic();
		ref1.test();
		System.out.println("Main end ");
	} 
}
