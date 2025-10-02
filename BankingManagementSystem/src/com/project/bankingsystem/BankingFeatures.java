package com.project.bankingsystem;

public class BankingFeatures {
	
	int Account_No;
	String  Name;
	double Balance;
	
	//Parameterized Constructor
	public BankingFeatures(int account_No, String name, double balance) {
		//super();
		this.Account_No = account_No;
		this.Name = name;
		this.Balance = balance;
	}
	
	//Deposite Amount
	void Deposite(double Amount)
	{
		Balance = Balance + Amount;
		System.out.println("----------------------------------------------------------------");
		System.out.println("The Current Balance (After Deposite Extra Amount) Is: "+Balance);
		System.out.println("----------------------------------------------------------------");
	}
	
	//Withdraw Amount
	void Withdraw(double Amount)
	{
		try
		{
			if(Amount > Balance)
			{
				throw new Exception("Insufficient Balance..!");
			}
			else
			{
				Balance = Balance - Amount;
				System.out.println("----------------------------------------------------------------");
				System.out.println("The Current Balance (After Withdrawn Your Amount) Is: "+Balance);
				System.out.println("----------------------------------------------------------------");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	
	//Display Account
	void DisplayAccount()
	{
		System.out.println("\n-------> Your Account Details <-------");
		System.out.println("--------------------------------------");
		System.out.println("Your Account Number Is: "+Account_No);
		System.out.println("Your Name Is: "+Name);
		System.out.println("Your Current Balance Is: "+Balance);
		System.out.println("--------------------------------------");
	}
	
	void CheckBalance()
	{
		System.out.println("----------------------------------------------------");
		System.out.println("Your Current Balance For "+Account_No+" : "+Balance);
		System.out.println("----------------------------------------------------");
	}
	
	  
}
