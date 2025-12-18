package javaPack;

public class MainBank 
{
	public static void main(String[] args)
	
	{
		AskInfo collect = new AskInfo();
		DisplayMain();
	}
	
	static void DisplayMain()
	{
		BankAccount myaccount = new BankAccount();
		myaccount.setAccountHolder("Mr.Pigis");
		myaccount.setBalance(1000000);
		
		System.out.println("User: " + myaccount.getAccountHolder());
		System.out.println("Balance: $" + myaccount.getBalance());
		
	}
}
