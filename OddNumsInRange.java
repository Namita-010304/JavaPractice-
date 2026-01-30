package class_practice;

public class OddNumsInRange {
	public static void ask(int n)
	{
		if(n>=50)
		{ 
			if(n%2!=0)
				System.out.println(n);
			ask(n-1);
		}
			
	}
	public static int call(int n)
	{
		if(n>5) return 0; 
		return n + call(n+1);
	}
	public static void main(String[]args)
	{
		//ask(500);
		System.out.println(call(1));
	}
}
