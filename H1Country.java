package com.HandsOnappln;
import java.util.*;

class NoMatchExcepion extends Exception{
	NoMatchExcepion(String s){
		super(s);
	}
}
public class H1Country {
	public void check(String country)throws NoMatchExcepion{
		if(country.equalsIgnoreCase("India"));
		else {
			throw new NoMatchExcepion("Not an Indian");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int num;
		String name,city,state,country;
		num=scan.nextInt();
		name=scan.next();
		city=scan.next();
		state=scan.next();
		country=scan.next();
		H1Country h=new H1Country();
		try {
			h.check(country);
		}
		catch(NoMatchExcepion e) {
			System.out.println("Exception occured: "+e);
		}
	}

}
