package class_practice;

public class PalindromesInRange 
{
	public static void main(String[]args)
	{
		for( int i = 100 ; i < 200 ; i++)
		{
			int temp = i , rev =0;
			while(temp >0) 
			{
				int digit = temp%10; 
				rev = rev*10 + digit;
				temp=temp/10;  
			} 
			if(i == rev)
				System.out.println( rev + " is a palindrome number.");
			else 
				continue;
				//System.out.println(rev + " is not a palindrome number.");
		}
	} 

}
