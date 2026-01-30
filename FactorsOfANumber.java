package class_practice;

import java.util.Scanner;

public class FactorsOfANumber {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		int n  = sc.nextInt();
		int cnt = 0 ; 
		for(int i = 1 ; i <= n ; i++){
			if(n % i == 0) { 
				System.out.print(i + " " );
				cnt++;
			}
		}
		System.out.println();
		if(cnt>2) {
			System.out.print(n + " is a composite number. " );
		}else {
			System.out.print(n + " is a prime number. " );
		}
			
	sc.close(); 
	}
}
