package class_practice;

public class PrimeFactorial {
	public static boolean isprime(int num)
	{
		if(num<=1) return false; 
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
				count++; 
		}
		if(count==2) return true; 
		else 
			return false;
	}
	public static void main(String []args)
	{ 

		for(int i = 14 ;i >= 5 ; i--)
		{     
			int fact=1;  
			if(isprime(i))
			{
				for(int j = 1 ; j <= i ; j++) 		
					fact = fact*j;  
			} else 
				continue;
			System.out.println("for " + i + " factorial is: "+fact); 
		} 
	}
}
