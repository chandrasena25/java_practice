// ATM 

import java.util.*;
public class ATM 
{
	public static void main(String [] args)
	{
		int balance = 100000,withdraw,deposit,pin=2341;
		Scanner sc = new Scanner(System.in);
		System.out.println("Automated Teller Machine ");
		while(true)
		{
			System.out.println();
			System.out.println("Choose 1 for Withdraw");
			System.out.println("Choose 2 for Deposit");
			System.out.println("Choose 3 for Check Balance");
			System.out.println("Choose 4 for Exit");
			System.out.println();
			System.out.println("Choose the operation you want to perform");
			System.out.println();
			int choice =sc.nextInt();
			switch(choice)
			{
			 	case 1:
					System.out.println("Enter pin : ");
				     int a=sc.nextInt();
						 if(a==pin)
				{
					System.out.println("Enter amount to be withdraw : ");
				}
				else
				{
					System.out.println("incorrect pin ");
				}
					withdraw = sc.nextInt();
					if(balance>=withdraw)
					{
						balance = balance - withdraw;
						System.out.println("Please Collect Your Cash");
						System.out.println();
						System.out.println("Last Transaction is Completed ");
			
					}
					else
					{
						System.out.println("Insufficient Amount ");
						System.out.println();
						System.out.println("Last Transaction is Cancelled ");

					}
					break;
				case 2:
					System.out.println("Enter pin : ");
				     int b=sc.nextInt();
						 if(b==pin)
				{
					System.out.println("Enter Amount to be Deposit : ");
					
					deposit=sc.nextInt();
					if(deposit<100){
						System.out.println("machine not take less than 100 notes ");
						System.out.println("deposit interms of 100 or more ");
					}
				}
				else
				{
					System.out.println("incorrect pin ");2
				}
					deposit = sc.nextInt();
					
					balance = balance + deposit;
					System.out.println("Amount "+deposit+" rupees are Deposit succefully ");
					System.out.println();
					System.out.println("Last Transaction is Completed ");
					break;
				case 3:
					System.out.println("Enter pin : ");
				     int c=sc.nextInt();
						 if(c==pin)
				{
					System.out.println("Availlable Balance : "+balance);
				}
				else
				{
					System.out.println("incorrect pin ");
				}
					System.out.println();
					System.out.println("Last Transaction is Completed ");
					break;
				case 4:
					System.out.println("Thank you :) ");
					System.exit(0);
			}
			System.out.println();
		}

	}
}