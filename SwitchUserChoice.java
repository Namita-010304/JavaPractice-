package class_practice;

import java.util.Scanner;

public class SwitchUserChoice {
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println(" A) for IT...... B) for HR ......C) for Fianace .......D) for Operations");
		String dept = sc.nextLine();
		switch(dept)
		{
			case "A":
				System.out.println("Press 1 for Developer 2 for Tester 3 fr DEvops Engineer");
				int itchoice  = sc.nextInt();
				switch(itchoice) { 
					case 1:
						System.out.println("IT Department: Developer");
						break;
					case 2:
						System.out.println("IT Department: Tester");
						break;
					case 3:
						System.out.println("IT Department: Devops Engineer");
						break; 
				}
				break;
				
			case "B":
				System.out.println("Press 1 fr recruiter 2 fr hr executive 3 fr payroll officer");
				int hrchoice = sc.nextInt();
				switch(hrchoice) {
				case 1:
					System.out.println("HR Department : Recruiter");
					break;
				case 2: 
					System.out.println("HR Department : HR Executive");
					break;
				case 3:
					System.out.println("HR Department : Payroll Officer");
					break;
				}
				break;
				
			case "C":
				System.out.println("Press 1 for Accountant 2 for Financial Analyst 3 for Auditor");
				int fianancechoice=sc.nextInt();
				switch(fianancechoice) {
				case 1:
					System.out.println("Fianance Department : Accountant");
					break;
				case 2: 
					System.out.println("finance Department : Financial Analyst");
					break;
				case 3:
					System.out.println("Finance Department : Auditor");
					break;
				}
				break;
				
			case"D":
				System.out.println("Press 1 for Operation Executive 2 for Team Lead 3 for Manager ");
				int operationschoice=sc.nextInt();
				switch(operationschoice) {
				case 1:
					System.out.println("Operations Deaprtment : Operation Executive");
				case 2:
					System.out.println("Operations Deaprtment : Team Lead ");
				case 3:
					System.out.println("Operations Deaprtment : Manager");
				}
				break;
		}
	sc.close();
	}
}
