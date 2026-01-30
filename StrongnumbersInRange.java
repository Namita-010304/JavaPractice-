package class_practice;


public class StrongnumbersInRange 
{
	public static void main(String [] args)
	{
		for( int i = 1 ; i <  1000 ; i++)
		{
			int temp = i;
			int sum = 0;	
			while(temp > 0)
			{
				int digit = temp%10; 
				int fact =1;
				for(int j =1; j <= digit ; j++)
				{
					fact = fact *j; 
				} 
				sum += fact;
				temp=temp/10;  
			}  
			if(sum==i) 
				System.out.println( sum + " is a strong number.");
		}
	}

}
