package class_practice;
import java.util.Scanner;
public class XylemPloemNumber {
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int outer_sum = n % 10 , inner_sum=0;
		n = n/10;
		
		while(n > 10) 
		{
			int digit = n % 10; 
			inner_sum += digit;
			n = n / 10;  
		}  
		outer_sum += n; 
		System.out.println( "Inner sum is: " + inner_sum + "  ----  " + "Outer sum is: "+outer_sum);
		sc.close();
	} 
}
