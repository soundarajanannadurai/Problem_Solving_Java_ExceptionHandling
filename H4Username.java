package com.HandsOnappln;
import java.util.*;

class InvalidUsernameException extends Exception{
	InvalidUsernameException(String a){
		super(a);
	}
}
class InvalidPasswordException extends Exception{
	InvalidPasswordException(String a){
		super(a);
	}
}

public class H4Username {
	public boolean validateUsername(String name)throws InvalidUsernameException{
		int n=name.length();
		char arr[]=name.toCharArray();
		if(n>=8 && n<=30 && ((arr[0]>='a'&& arr[0]<='z')|| (arr[0]>='A'&& arr[0]<='Z'))) {
			for(int i=0;i<n;i++) {
				if(((arr[i]>='a'&& arr[i]<='z')|| (arr[i]>='A'&& arr[i]<='Z')));
				else {
					throw new InvalidUsernameException("Invalid username");
				}
			}
		}
		else {
			throw new InvalidUsernameException("Invalid username");
		}
		return true;
	}
	public boolean validatePassword(String pass)throws InvalidPasswordException{
		int n=pass.length();
		char arr[]=pass.toCharArray();
		if(n>=8) {
			int l=0,u=0,d=0,o=0;
			for(char i:arr) {
				if(i>='a'&& i<='z') {
					l++;
				}
				else if(i>='A'&& i<='Z') {
					u++;
				}
				else if(i>='0'&&i<='9') {
					d++;
				}
				else {
					o++;
				}
			}
			if(l!=0&&u!=0&&d!=0&&o!=0);
			else {
				throw new InvalidPasswordException("Invalid password");
			}
		}
		else {
			throw new InvalidPasswordException("Invalid password");
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String name,pass;
		name=scan.next();
		pass=scan.next();
		boolean b=false,c=false;
		H4Username a=new H4Username();
		try {
			b=a.validateUsername(name);
		}
		catch(InvalidUsernameException e) {
			System.out.println("Exception occured"+e);
		}
		
		try {
			c=a.validatePassword(pass);
		}
		catch(InvalidPasswordException ex) {
			System.out.println("Exception occured"+ex);
		}
		if(b==true&&c==true) {
			System.out.println("Welcome "+name);
		}
	}

}
