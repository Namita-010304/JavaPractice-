package class_practice;

import java.util.Scanner;

public class TravelTicketBooking {
	public static void main(String []args) {
		double mul =0.0;
		String travel ="";
		String travel_class="";
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter passenger id here:");
		int id = sc.nextInt();
		
		System.out.println("Enter passenger's name:");
		String name = sc.next();
		
		sc.nextLine();
		System.out.println("Enter age of the passenger"); 
		int age = sc.nextInt();
		
		System.out.println("Choose Travel-Type 1-Bus 2-Train 3-Flight");
		int travel_choice=sc.nextInt();
		
		System.out.println("Enter base fare here in decimal format");
		double base_fare = sc.nextDouble();
		
		System.out.println("Are you a goverment exployee ?");
		boolean gov = sc.nextBoolean();
		
		if(age<5) {
			System.out.println("Free Ticket - No Booking Required. ");
			return;
		}
		if(age>80) {
			System.out.println("Medical Clearance Required. ");
			return;
		}
		else {
		
			switch(travel_choice) { 
				case 1:
					travel = "bus";
					System.out.println("Press 1 for Sleepper 2 for Seater");	
					int bus=sc.nextInt();
					switch(bus) { 
					case 1:
						travel_class = "sleeper";
						mul=1.2;
						break;
					case 2:
						travel_class = "Seater";
						mul=1.0;
						break; 
					}
					break;
				case 2:
					travel = "train";
					System.out.println("Press 1 for General 2 for Sleepper 3 for 3AC");	
					int train=sc.nextInt();
					switch(train) {
					case 1:
						travel_class = "General";
						mul = 1.0;
						break;
					case 2:
						travel_class = "Sleeper";
						mul = 1.3;
						break;
					case 3:
						travel_class = "3rd AC";
						mul=1.6;
						break; 
					}
					break; 
				case 3:
					travel="flight";
					System.out.println("Press 1 for Economy 2 for Business");	
					int flight=sc.nextInt();
					switch(flight) {
					case 1:
						travel_class = "Economy";
						mul = 2.5;
						break;
					case 2:
						travel_class = "Business";
						mul=3.5;
						break;
					}
					break;
			}
		}
		double total = base_fare * mul;
		double fare=0.0;
		if(age>=60) 
			fare = 0.7*total;
		else if(age>=5 && age<=12) 
			fare = 0.5*total;
		else if(gov) 
			fare = 0.85*total;  
		else fare = total;
		
		String status="";
		if(fare>=10000) {
			if(travel_choice==3)
				status = "Confirmed";
			else 
				status = "Waiting List";
		}else {
			status="Confrimed";
		}
		System.out.println("The name of Passenger entered is " + name);
		System.out.println("The Passenger id we have is "+ id);
		System.out.println("Travel type Chosen "+ travel + " " + travel_class + "class");		
		System.out.println("The base fare of the passenger is "+ base_fare); 
		System.out.println("The discount applied is "+ (total-fare)); 
		System.out.println("The final fare of the employee is "+ fare);
		System.out.println("Booking Staus: " + status );
		sc.close();
	}
}
