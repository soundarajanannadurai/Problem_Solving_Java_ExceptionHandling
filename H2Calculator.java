package com.HandsOnappln;
import java.util.*;

class InvalidInputException extends Exception{
	InvalidInputException(String a){
		super(a);
	}
}
public class H2Calculator {
	public void validate(int a,int b)throws InvalidInputException{
		if(a>=0 && b>=0) {
			if(a==0||b==0||a==1||b==1) {
				if(b==0) {
					throw new InvalidInputException("multiplier or multiplicand should not be 0 or 1 and Cannot divide by zero");
				}
				throw new InvalidInputException("multiplier or multiplicand should not be 0 or 1");
			}
			else if(b==0) {
				throw new InvalidInputException("Cannot divide by zero");
			}
			else {
				System.out.println("Addition: "+(a+b));
				System.out.println("Substruction: "+(a-b));
				System.out.println("Multiplication: "+(a*b));
				System.out.println("Division: "+(a/b));
			}
		}
		else {
			throw new InvalidInputException("Cannot perform arithmetic operation with non-numeric characters");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		H2Calculator c=new H2Calculator();
		try {
			c.validate(a, b);
		}
		catch(InvalidInputException e) {
			System.out.println("Exception occuried: "+e);
		}
		scan.close();
	}

}
