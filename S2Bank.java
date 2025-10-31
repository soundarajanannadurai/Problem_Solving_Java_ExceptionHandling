package com.selfPracticeappln;
import java.util.*;
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String s){
		super(s);
	}
}
class Account{
	double balance;
	Account(double balance){
		this.balance=balance;
	}
	void withdraw(double amount)throws InsufficientBalanceException{
		if(amount>balance) {
			throw new InsufficientBalanceException("Invalid amount");
		}
		else {
			this.balance-=amount;
			System.out.println("Amount withdraw successfully");
		}
	}
}
public class S2Bank {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		Account a=new Account(5000);
		double amt=scan.nextDouble();
		try {
			a.withdraw(amt);
		}
		catch(InsufficientBalanceException e) {
			System.out.println(e);
		}
	}
}
