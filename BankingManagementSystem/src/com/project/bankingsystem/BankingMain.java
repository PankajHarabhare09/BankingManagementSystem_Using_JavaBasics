package com.project.bankingsystem;
import java.util.*;
public class BankingMain {
	
	public static void main(String[] a)
	{
		Scanner scanner = new Scanner(System.in);
		try
		{
			// Using Array For hold Max-To-Max 10 Accounts 
			BankingFeatures features[] = new BankingFeatures[10];
			
			//Using Count For Remember Account Number.
			 int count = 0;
			 
			//Using Found For Check Bank Account Is Present Or Not
			 boolean found = false;
			 
			 while(true)
			 {
				 System.out.println("\n-------> Banking Management System <-------");
				 System.out.println("-------------------------------------------");
				 System.out.println("\tWhat You Want To Do..!!");
				 System.out.println("-------------------------------------------");
				 System.out.println("-->\t1.Create New Account..!");
				 System.out.println("-->\t2.Display Account..!");
				 System.out.println("-->\t3.Deposite Amount..!");
				 System.out.println("-->\t4.Withdraw Amount..!");
				 System.out.println("-->\t5.Check Balance..!");
				 System.out.println("-->\t6.Exit..!");
				 
				 System.out.println("Enter Your Choice Please: ");
				 int choice = scanner.nextInt();
				 
				 switch(choice)
				 {
				 //Account Create
				 case 1:
					 System.out.println("Enter Your Account No: ");
					 int Account_No = scanner.nextInt();
					 
					 //Consume Next Line
					 scanner.nextLine();
					 System.out.println("Enter Your Name: ");
					 String Name = scanner.next();
					 
					 System.out.println("Enter Your Amount That You Want To Deposite 1st Time: ");
					 double Balance = scanner.nextDouble();
					 
					 
					 features[count] = new BankingFeatures(Account_No , Name , Balance);
					 count++;
					 System.out.println("-------------------------------------------");
					 System.out.println("\tCongratulation..!!!\nAccount Crreated Successfully..!!!");
					 System.out.println("-------------------------------------------");
					 break;
					 
				 //Display Account
				 case 2:
					 System.out.println("Enter Your Account_No That You Want To Check: ");
					 int Search_Account = scanner.nextInt();
					 
					 //found = false;
					 
					 for(int i = 0 ; i < count ; i++)
					 {
						 if(features[i].Account_No == Search_Account)
						 {
							 features[i].DisplayAccount();
							 found = true;
							 break;
						 }
							 
					 }
					 if(!found)
					 {
						 System.out.println("Account Not Found..!!!");
					 }
					 break;
					 
				 //Deposite Amount
				 case 3:
					 System.out.println("Enter The Account Number In That You Want To Deposite Your Amount");
					 int Deposite_Account = scanner.nextInt();
					 //found = false;
					 
					 for(int i = 0 ; i < count ; i++)
					 {
						 if(features[i].Account_No == Deposite_Account)
						 {
							 System.out.println("Enter Amount Of Deposite: ");
							 double Deposite_Amount = scanner.nextDouble();
							 
							 features[i].Deposite(Deposite_Amount);
							 found = true;
							 break;
						 }
					 }
					 if(!found)
					 {
						 System.out.println("Account Not Found..!!!");
					 }
					 break;
					 
					 
				 //Withdraw Amount
				 case 4:
					 System.out.println("Enter Account Number From You Want To Withdraw Amount");
					 int Withdraw_Account = scanner.nextInt();
					 
					 for(int i = 0 ; i < count ; i++)
					 {
						 if(features[i].Account_No == Withdraw_Account)
						 {
							 System.out.println("Enter Amount That You Want To Withdraw: ");
							 double Withdraw_Amount = scanner.nextDouble();
							 
							 features[i].Withdraw(Withdraw_Amount);
							 found = true;
							 break;
						 }
					 }
					 if(!found)
					 {
						 System.out.println("Account Not Found..!!!");
					 }
					 break;
					 
				 //Check Balance
				 case 5:
					 System.out.println("Enter Account Number That You Check Balance Of It: ");
					 int CheckBalance_Account = scanner.nextInt();
					 
					 for(int i = 0 ; i < count ; i++)
					 {
						 if(features[i].Account_No == CheckBalance_Account)
						 {
							 features[i].CheckBalance();
							 found = true;
							 break;
						 }
					 }
					 if(!found)
					 {
						 System.out.println("Account Not Found..!!!");
					 }
					 break;
					
				 //Exit
				 case 6:
					 System.out.println("Thank You For Using Banking Management System..!!!");
					 System.exit(0);
					 break;
					 
				 default:
	                 System.out.println("Invalid Choice! Try again.");
				 }
				
			 }
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		finally
		{
			scanner.close();
		}
	}

}
