package class_practice;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SETTT {
	public static void main(String []args)
	{
		List<Integer> al= new ArrayList<Integer>();
		al.add(10);
		al.add(12);
		al.add(13);
		
		al.add(14);
		al.add(null);
		al.add(15);
		al.add(11);
		al.add(16);
		al.add(98);
		al.add(98);
		
		Set <Integer> st = new LinkedHashSet<Integer>();
		st.addAll(al);
		System.out.println(st);
		
		
		}
}
