package class_practice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListRemove {
	public static void main(String[]args)
	{
		int []a = {10,21,23,25,24,26,28,22};
		int n = a.length;
		List<Integer> al = new ArrayList<Integer>();
		
		for(int i : a)
		{
			al.add(i);
		}
		for( int i =n-1;i>=0;i--) //shuru se krte to by chance choot jata koi odd list me 
		{
			if(al.get(i) %2!=0)  
				al.remove(i);     
		}
		
		
		System.out.println(al);
		Iterator<Integer> itr =  al.iterator();
		while(itr.hasNext())
		{
			itr.next();
			itr.remove();
			System.out.println(al); // iterator me to string method overridden h 
		}
		
		
	}
}
