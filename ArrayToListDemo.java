package class_practice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List; 

public class ArrayToListDemo {
	public static void main(String[] args) {

        // Step 1: Create an array
        int[] arr = {10, 20, 30, 40, 50};
        
        for (int x : arr) {
            if (x == 30) {
                break;   // exits the loop completely
            }
            System.out.println(x); 
        }
        
        // Step 2: Create an empty list
        List<Integer> list = new ArrayList<>();

        // Step 3: Add each array element to the list
        for (int i = 0; i < arr.length; i++) {
            list.add(arr[i]);   // auto-boxing (int → Integer)
        }
        System.out.println("List using loop: " + list); 

        
        
        
        
        List<Integer> list2 = Arrays.asList(10, 20, 30, 40, 50 , 60 , 70, 80);
        
        
        
        
        
        // Step 4: Print the list
        System.out.println("List using loop: " + list2); 
    }
}
