package class_practice;

import java.util.Scanner;

public class AbundantNumber {
	public static int abundant(int n)
	{
		int sum = 0;
		for(int i = 1;i<n;i++)
		{
			if(n%i==0)  
				sum += i;
		} 
		System.out.println( sum + " is sum of the factors of the no.");
		if(sum>n) 
			return 1; //abundant 
		else  
			return 0;	//not abundant
		}
	public static void main(String [] args) 
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(abundant(n)!=0)
			System.out.println(abundant(n) + " means it is an abundant number");
		sc.close();  
	}
}
