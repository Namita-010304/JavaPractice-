package class_practice;

import java.util.Iterator;
import java.util.LinkedList;


public class LinkLisst {
	public static void main(String [] args)
	{
		LinkedList<Integer> list1 = new LinkedList<Integer>();  
//		Add compartments in the following order: 101, 102, 103, 104, 105, 106
		list1.add(101);
		list1.add(102);
		list1.add(103);
		list1.add(104);
		list1.add(105);
		list1.add(106);
		
		int indexof102 = list1.indexOf(102);
		if(indexof102!=-1)
		{
			list1.add(indexof102+1,999);
		}
		
	
		Iterator<Integer> it = list1.iterator();
		while(it.hasNext())
		{
			int comp =  it.next();
			if(comp%2==0)
			{
				it.remove();
			}
		}
		java.util.LinkedList<Integer>reversedList= new java.util.LinkedList<>();
		 for(int i = list1.size()-1;i>=0;i--)
		 {
			 reversedList.add(list1.get(i));
		 }
		 list1=reversedList;
		 int idx = list1.indexOf(105);
		 if(idx!=-1)
			 System.out.println("Found at: " + idx);
		 else 
			 System.out.println("Not Found." );

	}

}
