package com.practise;

public class ATM {
	private int pin=1234;
	private double balance=10000;
	
	boolean checkPin(int enteredPin) {
		return pin==enteredPin;
	}
	void checkBalance() {
		System.out.println("Available Balance : " + balance);
	}
	void withdrawMoney(double amount) {
		if(amount <=0) {
			System.out.println("Invalid Amount");
		}else if(amount >balance) {
			
		}else {
			balance=balance-amount;
			System.out.println("Withdreawal Successful");
			System.out.println("Ramaining Balance : " + balance);
		}
	}
   void depositMoney(double amount) {
	   if(amount >0) {
		   balance = balance+amount;
		   System.out.println("Deposit Successful");
		   System.out.println("Available Balance : " + balance);
	   }else {
		   System.out.println("Invalid Amount");
	   }
   }
   
}

