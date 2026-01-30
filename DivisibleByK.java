package class_practice;

import java.util.Scanner;
public class DivisibleByK {
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		int n = 7;
		int[] arr = {9,18,-13,8,-7,10,-8};
		int k =18;
		int cnt=0;
		for(int i =0 ;i<n;i++)
		{
			if(arr[i]%k==0) 
				cnt++;
		}
		System.out.println(cnt);
		sc.close();
	}
}
