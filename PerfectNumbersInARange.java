package class_practice;

public class PerfectNumbersInARange {
		public static void main(String[] args)
		{
			int count=0;
			for(int n=1;n<=100;n++)
			{
				int sum=0;
				for(int i =1; i<n;i++)
				{
					if(n%i==0)
						sum=sum+i;
					
				}
				if(sum==n) 
				{
					count++; 
					System.out.println(n);
				}
			}
				System.out.println(count + " is no of perfect numbers");
		}
	}


