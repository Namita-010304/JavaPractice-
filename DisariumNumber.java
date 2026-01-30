package class_practice;
import java.util.Scanner;

public class DisariumNumber {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp = n, temp1 = n;
		int sum = 0, cnt = 0;
		while(n > 0)
		{
			cnt++;
			n=n/10;  
		}  
		while(temp >0) 
		{
			int digit = temp%10; 
			sum = sum + (int)Math.pow(digit,cnt); 
			cnt--;
			temp=temp/10;  
		}  
		System.out.println( sum );
		if(sum==temp1)
			System.out.println( sum + " is dysarium number ");
		else 
			System.out.println( sum + " is not a  dysarium number ");

		sc.close(); 
	}
}
