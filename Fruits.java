package class_practice;

import java.util.Scanner;

public class Fruits {
	public static void main(String []args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Fruit here: ");
		String fruit = sc.nextLine(); 
		switch(fruit) {
		case"apple": 
			System.out.println("Apples are rich in vitamin c"); 
			break; 
		case"banana":
			System.out.println("bananas are great source of potassium"); 
			break;
		case"orange":
			System.out.println("ranges are packed wit vitamin c ");
			break;
		case "mango":
			System.out.println("mangoes are  the king of fruits!");
			break;
		default:
			System.out.println("Sorry! i dont have information about thay fruit.");
		}
		System.out.print("Enter grade here: ");
		String grade = sc.nextLine();
		
		switch(grade) {
		case"A":
			System.out.println("excellent");
			break;
		case"B": 
			System.out.println("good");
			break;
		case"C":
			System.out.println("fair ");
			break;
		case "D":
			System.out.println("pass");
			break;
			
		default:
			System.out.println("fail");
		}
		sc.close();
	}

}
