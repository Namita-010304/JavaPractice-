package class_practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;

public class SetsProgram {
	public static void main(String [] args)
	{
		 HashSet <Integer>st = new HashSet<Integer>(); 

//q1
		 int [] arr = {1,2,3,4,5,6,7,8,9,1,3,5,7};
		 for(int i:arr)
		 {
			 st.add(i);
		 }
		 System.out.println("Unique elements: " + st);
		 
		 
		 
//q2
		 HashSet <Character>stt = new HashSet<Character>(); 

		 String str = "Programming python ";
		 for(char ch : str.toCharArray())
		 {
			 stt.add(ch);
		 }
		 System.out.println( stt.size()+ " Unique elements: " + stt); 
		 
//q3
		 int [] arr1 = {1,2,3,4,5,6,7,8,9,1,3,5,7};
		 int[] arr2  = {4, 5, 6, 7, 8, 9,10,11,12,13,14};
		 
		 HashSet<Integer> s1 = new HashSet<Integer>();
		 for(int i : arr1){
			 s1.add(i);
		 }
		 HashSet<Integer> common = new HashSet<Integer>();
		 for(int i : arr2){
			 if(s1.contains(i)){
				 common.add(i);	 
			 }
		 }
	     System.out.println("Common elements: " + common);
	        
//q4 
	        int key = 9;
			 System.out.println("S1 elements: " + s1);
	        System.out.println( s1.contains(key)? "Yes":"No"); 
	
	
//q5
	        HashSet<Integer> one = new HashSet<>(Arrays.asList(1,2,3,4,5));
	        HashSet<Integer> two = new HashSet<>(Arrays.asList(1,9,3,8,7));
	        
	        HashSet<Integer> union = new HashSet<>(one);
	        union.addAll(two);
	        
	        System.out.println("Union: " + union);

	        
	        
//q6
	        Set<Integer> a = new HashSet<>(Arrays.asList(1, 2, 3,7,9));
	        Set<Integer> b = new HashSet<>(Arrays.asList(2, 3, 4,5));
	        a.retainAll(b);
	        System.out.println("Intersection: " + a);     
	              
	        
//q7       
	        Set<Integer> a1 = new HashSet<>(Arrays.asList(1, 2, 3, 7, 9,10));
	        Set<Integer> b1 = new HashSet<>(Arrays.asList(2, 3, 4,5));
	        a1.removeAll(b1);
	        System.out.println("Difference (A - B): " + a1);
	        
	        
//q8
	        
	        Iterator<Integer> it = a1.iterator();
	        while(it.hasNext())
	        {
	        	if(it.next()%2==0)
	        	{
	        		it.remove();
	        	}
	        }
	        System.out.println("After removing evens: " + a1);
	        
	        
//q9
	        
	        
	}
}
