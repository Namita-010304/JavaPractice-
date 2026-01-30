package class_practice;

import java.util.Stack;

public class ValidParenthesis {
	public static void main(String[] args)
	{
		Stack<Character> st = new Stack<Character>();
		
		String str= "({}(})((";
		
		int n = str.length(); 
		for(int i=0;i<n;i++)
		{
			if(st.isEmpty() || (str.charAt(i))=='(' || str.charAt(i)=='['|| str.charAt(i)=='{')
				st.push(str.charAt(i));
			else
			{
				if(st.isEmpty())
					return false; 
				char ch = st.peek();
				if( (ch=='{' && str.charAt(i)!='}')  || (ch=='[' && str.charAt(i)!=']') || (ch=='(' && str.charAt(i)!=')') )
					return false;
				st.pop();
			}
		}
		return st.isEmpty();
		
		
		
	}
}
