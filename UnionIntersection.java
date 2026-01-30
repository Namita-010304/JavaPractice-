package class_practice;

public class UnionIntersection {
	public static void main(String[]args)
	{
		int []arr1 = {1,9,3,8,5};
		int [] arr2 = {5,6,7,8,9};
		int m  = arr1.length;
		int n = arr2.length;
		int k =0;
		int [] arr3 = new int[Math.min(m, n)]; 
		int [] union = new int[m+n];
		int x = 0;
		for( int i =0;i<m;i++)
		{
			union[x]= arr1[i];
			x++;
		}
		for( int i =0;i<m;i++)
		{
			boolean found = false;
			for(int j=0;j<x ;j++)  // union check krenge  
			{
				if(union[j]==arr2[i])
				{
					found = true; 
					//union[j]=arr2[i];
				}
			}
			if (!found)  
			{
                union[x] = arr2[i];
                x++;
	         } 
		}
		System.out.println("Union array ");
		for(int i=0;i<x;i++) 
		{
			System.out.println(i + "th number is "+ union[i]);
		}
		
		
		
		
		
		
		
		for( int i =0;i<m;i++)
		{
			for(int j=0;j<n ;j++) 
			{
				if(arr1[i]==arr2[j])
				{
					arr3[k]= arr1[i];
					k++; 
				}
			} 
		}
		for(int i=0;i<k;i++) 
		{
			System.out.println(i + "th number is "+ arr3[i]);
		}
	} 
} 
