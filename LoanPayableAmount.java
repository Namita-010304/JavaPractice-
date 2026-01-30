//Loan Payable Amount Calculation
//Question Description
//A bank wants to compute the payable loan amount under different interest structures.
//Implement overloaded methods named loan to calculate the final payable amount based on the provided inputs.
//
//Overloads Required
//double loan(double principal)
//double loan(double principal, int years)
//double loan(double principal, int years, String loanType)
//
//Rules
//Base Interest
//	Default interest is 8% simple interest when only principal is provided.
//With Years
//	When years are provided, interest is compounded annually at 10%.
//With Loan Type
//	HOME → compound annually at 7%
//	AUTO → compound annually at 9%
//	PERSONAL → compound annually at 12%
//	
//Hardcoded Data Set to Use
//	Principal = 200000
//	Years = 5
//	Loan Type = "HOME"
//	
//Expected Output
//	HOME loan compound rate = 7%
//	Amount = 200000 * (1.0.07)^5 = 280510.35
package class_practice;

public class LoanPayableAmount {
	public static double loan(double principal)
	{
		double interest = 0.08;
		return principal*(1+interest); 		
	}
	public static double loan(double principal, int years)
	{
		double interest = 0.10;
		return principal*(Math.pow((1+interest),years)); 		
	}
	public static double loan(double principal, int years, String loanType)
	{
		double interest =0;
		if(loanType.equalsIgnoreCase("Home"))
			interest  = 0.07;
		else if(loanType.equalsIgnoreCase("Auto"))
			interest = 0.09;
		else if(loanType.equalsIgnoreCase("Personal"))
			interest=0.12;
		return principal*(Math.pow((1+interest),years)); 		
	}
	public static void main(String[]args) 
	{
		double principal = 200000;
		int years = 5;
		String loanType = "HOME";
		System.out.println(loan(principal));
		System.out.println(loan(principal,years)); 
		System.out.println(String.format("%.2f",loan(principal,years,loanType)));
		
		
	}
}
