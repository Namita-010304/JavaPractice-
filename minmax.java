package class_practice;
import java.util.Scanner;

public class minmax {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int a =sc.nextInt();
		int b = sc.nextInt();
		int c =sc.nextInt() ;
		int mini =0,maxi=0;
		
		if(a>b && a>c) 
			maxi = a;
		if(a<b && b>c) 
			maxi = b;
		if(c>b && a<c)  
			maxi = c;
		
		if(a<b && a<c) 
			mini = a;
		if(a>b && b<c) 
			mini = b;
		if(c<a && c<b) 
			mini = c;
		System.out.println("max of three given elemnts is " + maxi);
		System.out.println("min of three given elemnts is " + mini);
		

	}
}
