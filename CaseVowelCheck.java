package class_practice;

import java.util.Scanner;

public class CaseVowelCheck {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		
		if(Character.isLowerCase(ch) && (ch =='a' || ch =='e' || ch == 'i' || ch == 'o' || ch == 'u')) {
			int i = 10;
			do {
				System.out.println(i);
				i++;
			}while(i<20);
		}
		
		if(Character.isUpperCase(ch) && (ch =='A' || ch =='E' || ch == 'I' || ch == 'O' || ch == 'U')) {
			int i =-10;
			while(i>=-20) {
				i++;
			}			
		}
		
        if(Character.isLowerCase(ch) && ch !='a' && ch !='e' && ch != 'i' && ch != 'o' && ch != 'u') {
			for(int i=25;i>=15;i--){
				System.out.println(i);
			}
		}
        if(Character.isUpperCase(ch) && ch !='A' && ch !='E' && ch != 'I' && ch != 'O' && ch != 'U') {
        	for(int i=-25;i>=-15;i++){
				System.out.println(i);
			}
		}
		sc.close();
	}	
}
