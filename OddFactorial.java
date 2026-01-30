package class_practice;

public class OddFactorial {
	public static void main(String []args)
	{

		for(int i = 10 ;i>= 1 ; i--)
		{
			int fact=1;
			if(i%2!=0) 
			{
				for(int j = 1 ; j <= i ; j++)
				{
					fact = fact*j; 
				} 
			}
			System.out.println("factorial is: "+fact); 
		} 
	}
}
