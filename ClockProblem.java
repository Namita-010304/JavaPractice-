package class_practice;
import java.util.Scanner;
import java.util.Scanner;

public class ClockProblem {
	public static int clockProblem(int input1 , int input2)
	{
		int movement = input1 * input2;
		int result = movement % 12;
		
		if(result==0)
			result =12;
		
		return result;
	}
	public static void main(String []  args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("First number");
		int input1 = sc.nextInt();
		
		System.out.println("Second number");
		int input2 = sc.nextInt();
		
		int finalpos = clockProblem(input1,input2);
		System.out.println(finalpos);
		sc.close();
	}
}
