package class_practice;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Mapp {
	    public static void main(String[] args) 
	    {
	    	
	        Map hm = new HashMap(); 

	        System.out.println(hm.put(1, "Kabir")); // null
	        System.out.println(hm.put(12.2, 12.5)); // null
	        System.out.println(hm.put(1, "Mohit")); // Kabir
	        
	        System.out.println(hm); // {1=Mohit, 12.2=12.5}
	        System.out.println(hm.size()); // 2
	        System.out.println(hm.get(1)); // Mohit
	        System.out.println(hm.containsKey(12.2)); // true
	        System.out.println(hm.containsValue("Kabir")); // false
	        System.out.println(hm.remove(12.2)); // 12.5
	        System.out.println(hm); // {1=Mohit}
	        
	        System.out.println(hm.put(12.2, 12.5)); // null
	        System.out.println(hm.put(true, 10)); // null
	        System.out.println(hm.entrySet()); // [1=Mohit, 12.2=12.5, true=10]
	        System.out.println(hm.keySet()); // [1, 12.2, true]
	        System.out.println(hm.values()); // [Mohit, 12.5, 10]


	        // ===== ENTRY SET =====
	        Set entries = hm.entrySet();
	        System.out.println(entries);

	        for (Object obj : entries) {
	            System.out.println(obj);
	        }

	        // ===== KEY SET =====
	        Set keys = hm.keySet();
	        System.out.println("keys : " + keys);

	        Iterator itr = keys.iterator();
	        while (itr.hasNext()) {
	            System.out.println(itr.next());
	        }

	        // ===== VALUES =====
	        Collection values = hm.values();
	        System.out.println("values : " + values);

	        Iterator itr2 = values.iterator();
	        while (itr2.hasNext()) {
	            System.out.println(itr2.next());
	        	}

	    }
	}
