package com.selfPracticeappln;
import java.util.*;

class PayOutOfBoundsException extends Exception{
	 PayOutOfBoundsException(String s){
	 super(s);
	 }
}
class AccountManagement{
	 double curr=80000;
	 double max=30000;
	 void checkForDebit(double amt)throws PayOutOfBoundsException{
		 if(amt>max){
			 throw new PayOutOfBoundsException("Transaction exceeds maximum limit of ₹30000.");
		 }
	 }
	 void withdrawAmount(double amt)throws PayOutOfBoundsException{
		 checkForDebit(amt);
		 if (amt<=curr) {
			 curr-=amt;
			 System.out.println("Amount Withdrawn Successfully...");
			 System.out.println("Remaining Balance: ₹" + curr);
		 }
		 else {
			 throw new PayOutOfBoundsException("Insufficient Balance...");
		}
	 }
}
public class S4Transaction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter amount to withdraw: ");
		 double amt = sc.nextDouble();
		 AccountManagement a = new AccountManagement();
		 try {
			 a.withdrawAmount(amt);
		 }
		 catch (PayOutOfBoundsException e) {
			 System.out.println("Transaction Failed: " + e.getMessage());
		 }
	}

}
