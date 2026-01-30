package class_practice;
import java.util.Scanner;
public class EmployeeAccess {
	public static void main(String []args) {
		double allow=0.0;
		Scanner sc = new Scanner(System.in);
		System.out.print("enter employye id here:");
		int emp_id = sc.nextInt();
		
		System.out.println("Enter employee's name:");
		String name = sc.next();
		
		sc.nextLine();
		System.out.println("Enter age of the employee"); 
		int age = sc.nextInt();
		
		System.out.println("Choose department 1-IT 2-HR 3-Fianance");
		int dept_choice=sc.nextInt();
		
		System.out.println("Enter Salary here in decimal format");
		double salary = sc.nextDouble();
		
		if(age<21) {
			System.out.println("Employee is not eligible to work");
			
		}
		else {
			switch(dept_choice) {
				case 1:
					System.out.println("Press 1 for Developer 2 for Tester");				
					int itchoice = sc.nextInt();
					switch(itchoice) {
						case 1:
							allow=0.30;
							System.out.println("IT Department: Developer");
							break;
						case 2:
							allow=0.25;
							System.out.println("IT Department: Tester");
							break;
					}
					break; 
				case 2:
					System.out.println("Press 1 fr recruiter 2 fr hr executive");
					int hrchoice = sc.nextInt();
					switch(hrchoice) {
					case 1:
						allow=0.20;
						System.out.println("HR Department : Recruiter");
						break;
					case 2: 
						allow=0.22;
						System.out.println("HR Department : HR Executive");
						break;
					}
					break;
				case 3:
					System.out.println("Press 1 for Accountant 2 for Financial Analyst");
					int fianancechoice=sc.nextInt();
					switch(fianancechoice) {
					case 1:
						allow=0.28;
						System.out.println("Fianance Department : Accountant");
						break;
					case 2: 
						allow=0.26;
						System.out.println("finance Department : Financial Analyst");
						break;		
					}
					break;
			}
			
			
		}
		String access="";
		double final_salary = salary* (1+ allow) ; 
		if(final_salary >=60000) {
			if(dept_choice == 1) {
				access = "admin";
			}else {
				access = "manager"; 
			}
		}
		System.out.println("The name of employee entered is " + name);
		System.out.println("The Emplyee id we have is "+ emp_id);
		System.out.println(""); 
		System.out.println("The basic salary of the employee is "+ salary);
		System.out.println("The final salary of the employee is "+ final_salary);
		System.out.println("The access level of employee is " + access + "access" );
		sc.close();
	}
}
