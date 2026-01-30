package class_practice;

import java.util.Scanner; 

public class SwitchArea {
	public static void main(String[] args)
	{

		Scanner sc = new Scanner(System.in);
		System.out.println(" A) for Square...... B) for Reactangle ......C) for Circle .......D) for Triangle");
		String shape = sc.nextLine();
		switch(shape) 
		{
			case "A":       
				System.out.println("Enter dimensions below");
				int it  = sc.nextInt();
					System.out.println("Area of sqaure will be "+ it*it);
				break; 
			case "B":
				System.out.println("Enter dimensions below");
				int b  = sc.nextInt(); 
				int c =sc.nextInt(); 
				System.out.println("Area of reactangle will be "+ c*b);
				break;
			case "C":
				System.out.println("Enter dimensions below");
				int rad  = sc.nextInt();
				System.out.println("Area of circle will be "+ 3.14*rad*rad);
				break;
			case "D":
				System.out.println("Enter dimensions below");
				int bs  = sc.nextInt();
				int ht =sc.nextInt();
				System.out.println("Area of triangle will be "+ 0.5*bs*ht); 
				break;
	}
		sc.close();
}
}
