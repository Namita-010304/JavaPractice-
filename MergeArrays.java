package class_practice;

public class MergeArrays {
	public static void main(String []args)
	{
		int []arr1 = {1,2,3,4,5};
		int [] arr2 = {5,6,7,8,9};
		int m  = arr1.length;
		int n = arr2.length;
		int x = m + n;
		int [] arr3 = new int[x];
		
		for( int i =0;i<m;i++)
		{
			arr3[i] = arr1[i];
		}
		for(int i=0;i<n ;i++) 
		{
			arr3[m+i]= arr2[i];
		}
		for(int i=0;i<x;i++) 
		{
			System.out.println(i + "th number is "+ arr3[i]);
		}
	}
}
