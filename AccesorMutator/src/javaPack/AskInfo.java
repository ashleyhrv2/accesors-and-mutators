package javaPack;

import java.util.Scanner;

public class AskInfo 
{
	String fname;
	Scanner allinput = new Scanner(System.in);
	
	public AskInfo()
	{
		AllInfo();
	}
	
	public void AllInfo() 
	{
		System.out.println("Welcome to the Bank!");
		
		System.out.println("Please Enter your name: ");
		fname = allinput.nextLine();
		
		System.out.println("Please Enter account amount: ");
		int accountBalance = allinput.nextInt();
		
		
		
	}
	

	
}
