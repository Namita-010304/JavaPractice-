package class_practice;

public class RecursiveSequence {
	public static void printnums(int num)
	{ 
		if(num<=1000) 
		{
			System.out.println(num);
			printnums(++num);
		}
	}
	public static void main(String[] args) {
		printnums(1);
	}
}
