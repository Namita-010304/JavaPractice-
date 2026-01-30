package class_practice;

import java.util.Scanner;

public class SmartTrackerApp {
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size: ");
		int n = sc.nextInt();
		System.out.println("Enter arr elementts");
		double sum =0;
		int [] sales = new int[n];
		
		for( int i=0;i<n;i++) 
		{
			sales[i]=sc.nextInt();
		}
		System.out.println("enter size: ");
		int m = sc.nextInt();
		int [] temperatures = new int[m]; 
		System.out.println("Enter arr elementts");
		for( int i=0;i<n;i++) 
		{
			temperatures[i]=sc.nextInt();
		}
		//Temperature average Activity 1 
		int maxi =0,mini=0;
		for( int i=0;i<n;i++) 
		{
			sum+=temperatures[i];
			if(maxi < temperatures[i])
				maxi = temperatures[i];
			if(mini < temperatures[i])
				mini = temperatures[i];
		}
		double avg = Math.round(sum/temperatures.length);
		System.out.println("Average temperatures: " + avg);

		//Activity 2 hottest coldest day 

		System.out.println("Highest Temperature: "+maxi+"C");
		System.out.println("Lowest Temperature: "+mini+"C");
		//Activity 3 no of hot days 
		int cnt=0;
		for( int i=0;i<n;i++) 
		{
			if(temperatures[i]>30)
				cnt++;
		}
		System.out.println("Number of hot days(>30C): "+cnt);
		//Activity 4 Total average sales
		double sales_sum=0,sales_avg =0;
		for( int i=0;i<n;i++) 
		{
			sales_sum += sales[i];
		}
		sales_avg = sales_sum/n; 
		System.out.println("Total Sales: "+sales_sum);
		System.out.println("Average Sales: "+sales_avg);
		//Activity 5 
		int max_sales = sales[0];
		int min_sales = sales[0];
		int a=0,b=0,count=0;
		for( int i=0;i<n;i++)  
		{
			if(sales[i]>100)
				count++;
			if(sales[i] > max_sales)
			{
				max_sales=sales[i];
				a=i;
			}
			if(sales[i] < min_sales)
			{
				min_sales=sales[i];
				b=i;
			}
		}

		System.out.println("Highest Sales: "+max_sales+" on day "+a+1);
		System.out.println("Lowest Sales: "+min_sales+" on day "+b+1);
		//Activity 6
		System.out.println("Number of High Sales Days(>100): "+ count);
		//Activity 7
		int ans =0;
		System.out.println("Enter  target u wanna find");
		int target = sc.nextInt();
		for( int i=0;i<n;i++)  
		{
			if(sales[i]==target)
				ans=i; 
		}
		System.out.println("Sale "+target+" found on "+ ans);
		//Activity 8 
		System.out.println("Enter  target u wanna change:");
		int goal = sc.nextInt();
		System.out.println("Enter idx u wanna change:");
		int idx = sc.nextInt(); 
		
		sales[idx]=goal; 
		System.out.println("Updated sales for day "+ idx+" as " + sales[idx]);
		

		sc.close();
	}
}
