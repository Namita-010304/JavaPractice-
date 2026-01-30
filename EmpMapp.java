package class_practice;

import java.util.HashMap;
import java.util.Map;

public class EmpMapp {
	public static void main(String[]args)
	{
		Map<String,Integer> mp = new HashMap<String,Integer>();
		    mp.put("Amit", 45000);
	        mp.put("Riya", 60000);
	        mp.put("Kabir", 52000);
	        mp.put("Neha", 48000);
	        mp.put("Mohit", 75000);
	        mp.put("Pooja", 90000);

	        // 2️⃣ Print employees whose salary > 50000
	        System.out.println("Employees with salary greater than 50000:");
	        
	}
}
