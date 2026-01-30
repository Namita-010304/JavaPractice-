//String s = "java is a programming language it is a high level programming language" ;
// java = 1
// is = 2
// a = 2
// programming = 2
// language = 2
// it = 1
// high = 1
// level = 1
package class_practice;  
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Stringoccurences {
	public static void main (String[]args)
	{
		Scanner sc = new Scanner(System.in);
		String s  = sc.nextLine(); 
		s=s.toLowerCase();
		String [] words = s.split("\\s+");
		HashMap<String,Integer> mpp = new HashMap<>();
		for(String st : words)
		{
			if(mpp.containsKey(st)) 
				mpp.put(st, mpp.get(st)+1);
			else
				mpp.put(st,1);
		}
		for(String key : mpp.keySet())
		{
			System.out.println("Frequency of " + key + " is " + mpp.get(key));
		}
		sc.close();
	}
}
