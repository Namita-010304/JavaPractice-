package class_practice;
import java.util.Scanner;
public class FibonaccciSeries {
	public static void main(String []args)
	{
		int first  = 0 ;
		int second = 1;
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		
		for(int i = 1 ;i<=n;i++)
		{
			System.out.print(first  + " ");  

			int third = first+second;
			first = second;
			second = third ; 
		}
		
		sc.close();
		
	}

}
