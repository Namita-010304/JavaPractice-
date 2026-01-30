package class_practice;
import java.util.Scanner;

public class Classpractice {
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0); 
		if(Character.isLowerCase(ch)){
			if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u')
				System.out.println("lower vowel"); 
			else 
				System.out.println("lower consonant");
		}
		else if (Character.isUpperCase(ch)){ 
			if(ch=='A'|| ch=='E'|| ch=='I'|| ch=='O'|| ch=='U')
				System.out.println("upperr vowel"); 
			else 
				System.out.println("upperr consonant");			
		}
//		if(ch >='a'&& ch <='z')
//			System.out.println("it is small case");
//		else if ( ch>='0' && ch<='9') 
//			System.out.println("it is a digit");
//		else
//			System.out.println("it is a upper case ");	
		int n =sc.nextInt();
		String grade="";
		if(n>=90) grade = "A"; 
		else if(n<90 && n>=75) 
			grade = "B";
		else if(n>=60 && n<75) 
			grade = "C";
		else if(n<60 && n>=40) 
			grade = "B";
		else  
			grade = "Fail";
		System.out.println(grade);
		sc.close();
	}
}

