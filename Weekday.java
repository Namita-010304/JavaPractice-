package class_practice;
import java.util.Scanner; 
public class Weekday {
	public static void main(String[] args ) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter day here:");

		String day = sc.nextLine();
//		day = day.toLowerCase();
		if(day.equalsIgnoreCase("saturday")|| day.equalsIgnoreCase("sunday"))
			System.out.println("Day you entered is a weekend");
		else if(day.equalsIgnoreCase("monday")|| day.equalsIgnoreCase("tuesday") || day.equalsIgnoreCase("wednesday") || day.equalsIgnoreCase("thursday") || day.equalsIgnoreCase( "friday") )
			System.out.println("Day you entered is a weekday");
		else 
			System.out.println("Day you entered is an invalid day");
		
		System.out.print("enter year here:");
		int n = sc.nextInt();
		if( n%400==0 || ( n%4==0 && n%100!=0))
			System.out.println("Leap year");
		else  
			System.out.print("not a leap year");

		sc.close();
	}
}
