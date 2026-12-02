package com.practise;

import java.util.Scanner;

public class ATM_Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ATM a=new ATM();
		int attempts=0;
		boolean valid=false;
		
		while(attempts<3) {
			System.out.println("Enter ATM Pin :");
			int enteredPin=sc.nextInt();
			
			if(a.checkPin(enteredPin)) {
				valid=true;
				break;
				
			}else {
				attempts++;
				System.out.println("Incorrect Pin");
				System.out.println("Attempts left : " +(3-attempts));
			}
		}
		if(valid) {
			int choice;
			do {
				System.out.println("\n===========ATM MENU========");
				System.out.println("1. Check Balance");
				System.out.println("2. Withdraw Money");
				System.out.println("3.Deposit Money");
				System.out.println("4. Exit");
				
				System.out.println("Enter Choice:");
				choice =sc.nextInt();
				
				switch(choice) {
                   
				case 1:
					a.checkBalance();
					break;
					
				case 2:
				System.out.println("Enter Amount");
				double withdraw = sc.nextDouble();
				a.withdrawMoney(withdraw);
				break;
				
				case 3:
				System.out.println("Enter Amount");
				double deposit=sc.nextDouble();
				a.depositMoney(deposit);
				break;
				
				case 4:
				System.out.println("Thank You !");
				break;
				
				default:
					System.out.println("Invalid Choice");
				}
				
			}while(choice != 4);
			
			
			
		}else {
			System.out.println("ATM Blocked.Maximum Attempts Reached .");
	
		}
		sc.close();
	}
}

