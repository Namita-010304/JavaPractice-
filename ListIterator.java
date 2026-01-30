package class_practice;

import java.util.ArrayList;
import java.util.List; 
//import java.util.ListIterator;

public class ListIterator {
	public static void main(String[] args)
	{
		String [] a = {"suraj", "mridul","kabir","girish"};
		
		List<String> al =new  ArrayList<String>();
		for(String i:a)  
		{
			al.add(i); 
		} 
		System.out.println(al);

		java.util.ListIterator<String> ltr = al.listIterator();
		
		System.out.println("aage");
		while(ltr.hasNext())
		{
			System.out.println(ltr.next());
		}
		System.out.println("ulta");

		while(ltr.hasPrevious())
		{
			System.out.println(ltr.previous());
		}
	}
}
