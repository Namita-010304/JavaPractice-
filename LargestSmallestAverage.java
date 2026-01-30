package class_practice;
import java.util.Scanner;

public class LargestSmallestAverage {
		public static void main(String []args)
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("enter size: ");
			int n = sc.nextInt();
			System.out.println("Enter arr elementts");
			double sum =0;
			int [] arr = new int[n];
			for( int i=0;i<n;i++) 
			{
				arr[i]=sc.nextInt();
			}
			
			int smallest =arr[0], largest = arr[0];
			
			for( int i=0;i<n;i++)  
			{
				if(arr[i]>largest)
					largest = arr[i];
				if(arr[i]<smallest)
					smallest = arr[i];
			}
			int cnt1=0;
			for( int i=0;i<n;i++)  
			{
				if(arr[i]==largest || arr[i]==smallest) {
					cnt1++;
					sum = sum+arr[i];
					}
			}
			
			double avg = sum/(cnt1);
			System.out.println("Average of largest and smallest is " + avg);
			
			sc.close();
		}
	}


