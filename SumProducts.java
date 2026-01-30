package class_practice;

public class SumProducts {
	public static void main(String[]args) {
		int sum = 0;
		int product = 1;
		for(int i = 1 ; i < 10 ; i++){
			sum+=i;
			product*=i;
		}
	System.out.println("sum is: " +sum + " product is: "+ product);
	}
}


