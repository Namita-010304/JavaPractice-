package class_practice;

import java.util.Set;
import java.util.TreeSet;

public class TreeSett {
	public static void main(String[]args)
	{
		Set<String> ts = new TreeSet<String>();
		ts.add("ABC");
		ts.add("TYU");
		ts.add("LAAL");
		ts.add("PEELA");
		ts.add("Kabir");
		ts.add("QWER");
		
		System.out.println("ASC"  + ts);
		TreeSet<String> dts = (TreeSet)ts;
		System.out.println("DESC:" + dts);
		
	}
}
