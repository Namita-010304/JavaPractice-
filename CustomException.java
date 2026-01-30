package class_practice;

import java.util.Scanner;
class NotElegibleException extends Throwable
{
	public NotElegibleException (String msg)
	{
		System.out.println(msg);
	}
}
public class CustomException 
{
	public static void main(String [] args)
	{ 
		  Scanner sc = new Scanner(System.in);
		  System.out.print("Eneter age: ");
		  int n = sc.nextInt(); 
	        try 
	        {
	        	eligible(n);
	        }
	        catch(NotElegibleException e)
	        {
	        	 e.printStackTrace();
	        }
	}
	public static void eligible(int n ) throws NotElegibleException
	{
    	if(n>=18)
    	{
    		 System.out.println("eligible fr voting"); 
    	}
    	else
    	{
    		throw new NotElegibleException("Not ur age buddy!");
    	} 
	}
	
}
