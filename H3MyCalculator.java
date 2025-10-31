package com.HandsOnappln;
import java.util.*;

class InvalidInputExceptions extends Exception{
	InvalidInputExceptions(String a){
		super(a);
	}
}
public class H3MyCalculator {
	public long power(int n,int p)throws InvalidInputExceptions{
		if(n<0||p<0) {
			throw new InvalidInputExceptions("n or p should not negative");
		}
		else if(n==0&&p==0) {
			throw new InvalidInputExceptions("n and p should not be Zero ");
		}
		else {
			return (long)Math.pow(n, p);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int p=scan.nextInt();
		H3MyCalculator a=new H3MyCalculator();
		try {
			long res=a.power(n, p);
			System.out.println(res);
		}
		catch(InvalidInputExceptions e) {
			System.out.println("Exception occured: "+e);
		}
		scan.close();
	}
}
