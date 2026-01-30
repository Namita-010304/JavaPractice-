package class_practice;

public class SpecialNumbersInARange {
	public static void main(String [] args)
	{
	
		for(int i =1;i<=100;i++)
		{
			int sum =0, prod =1;
			int temp = i;
			while(temp>0)
			{
				int digit = temp%10;
				sum += digit;
				prod *= digit;
				temp=temp/10;  
			}
			if(i == (sum+prod))
				System.out.println("Special Number: " + i +"(original), " + (sum+prod) + "Sum of sum and product of the digits");
			
		}
	}
}
