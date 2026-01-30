package class_practice;

import java.util.Stack;

public class Stacckkk 
{

	public static void main(String[] args) 
	{ 
		Stack<Integer> st =  new Stack<Integer>();
		
		System.out.println(st.empty());
//		System.out.println(st.peek()); EmptyStackException
//		System.out.println(st.pop()); EmptyStackException
		
		System.out.println(st.push(10));
		st.push(14);
		st.push(16);
		st.push(12);
		st.push(13);
		System.out.println(st);
		System.out.println(st.peek());
		System.out.println(st.peek());
		System.out.println(st.pop());
		System.out.println(st);
		System.out.println(st.empty());

//		for(int i = 0;i<v.size();i++) 
//		{
//			System.out.println(v.get(i));
//		}
//		
//		System.out.println("-----");
//		Iterator<String> itr = v.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
	}
}

	
