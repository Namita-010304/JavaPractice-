package class_practice;

import java.util.ArrayList;

//Banking System (Main Question)
//- Create an interface BankOperations with methods deposit(), withdraw(), and checkBalance().
//- Create an abstract class Account with encapsulated fields accountNo, holderName, and balance.
//- Create SavingsAccount and CurrentAccount classes (extend Account and implement BankOperations).
//- Store multiple accounts in an ArrayList<Account>.

//Demonstrate runtime polymorphism while performing operations.
//	Add features:
//	Add a new account
//	Remove an account by account number
//	Search for an account
//	Display all accounts
//	Deposit/Withdraw money into/from a chosen account
public class Practice1 {
	public static void main(String [] args)
	{
		ArrayList<Account> accounts = new ArrayList<Account>();  
		SavingsAccount acc = new SavingsAccount(); 
		
		accounts.add(acc); 
		accounts.remove(acc);
		accounts.contains(acc);
		System.out.println(accounts);
	}
}
interface BankOperations
{
	 public double deposit(double amt );
	 public double withdraw(double amt);
	 public double checkBalance(); 
}
abstract class Account
{
	private int accountNo;
	private String holderName;
	private double balance;
	
	public Account(int accountNo,String holderName,double balance )
	{
		
	}
	public int getaccountNo()
	{
		return this.accountNo;
	}
	public void setaccountNo(int accountNo)
	{
		this.accountNo=accountNo;
	}
	public void setholdername(String holderName)
	{
		this.holderName=holderName;
	}
	public String getholderName()
	{
		return this.holderName;
	}
	public void setBalance(double balance)
	{
		this.balance=balance;
	}
	public double getBalance()
	{
		return this.balance;
	}
	
}
class SavingsAccount extends Account implements BankOperations
{
	
	@Override
	public double deposit(double amt)
	{
		setBalance( amt + getBalance());
		return getBalance();
	}
	@Override
	public double withdraw(double amt)
	{
		setBalance( getBalance() -  amt) ; 
		return getBalance();
	}
	@Override 
	public double checkBalance()
	{
		return getBalance(); 
	}
}
class CurrentAccount  extends Account implements BankOperations 
{
	@Override
	public double deposit(double amt)
	{
		setBalance( amt + getBalance());
		return getBalance();
	}
	@Override
	public double withdraw(double amt)
	{
	 if (amt <= getBalance()) {
	        setBalance(getBalance() - amt);
	    }
	    return getBalance(); 
	} 
	@Override
	public double checkBalance()
	{
		return getBalance();
	}
}
