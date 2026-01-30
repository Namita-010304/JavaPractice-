package class_practice;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayContains 
{
	public static void main(String[]args)
	{
		String [] s = {"Mridul" , "absd","qwerty","tyeri"};
		List<String> al = new ArrayList<>();
		for(String name : s) 
		{
			al.add(name);
		}
		Scanner sc = new Scanner(System.in);
		System.out.print("What u wanna find?  ");
		String search = sc.next();
		if(al.contains(search))
		{
			int f = al.indexOf(search);
			System.out.println("got it at "+f);
		}
		else 
			System.out.println(" not got it ");
	}
}
