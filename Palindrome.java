package class_practice;
import java.util.Scanner;
public class Palindrome {
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp = n , rev =0;
		while(temp >0) 
		{
			int digit = temp%10; 
			rev = rev*10 + digit;
			temp=temp/10;  
		} 
		if(n == rev)
			System.out.println( rev + " It is a palindrome number.");
		else 
			System.out.println(rev + "It is not a palindrome number.");
		sc.close();
	} 
}
