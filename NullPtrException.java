package class_practice;

import java.util.Scanner;

public class NullPtrException {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = null;
        try 
        {
        	int len = str.length();
            System.out.println("Length is  " + len);
        }
        catch (NullPointerException e) { 
            System.out.println("Error: Attempted to access a null object!"+e); 
        } 
        finally 
        {
            System.out.println("Program execution completed.");
            sc.close(); 
        }
    }
}
