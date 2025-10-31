package com.selfPracticeappln;
import java.util.*;

class InvalidEmpNumberException extends Exception{
	 InvalidEmpNumberException(String s){
		 super(s);
	 }
}
class InvalidDateOfJoinException extends Exception{
	 InvalidDateOfJoinException(String s){
		 super(s);
	 }
}
class Employee{
	 int empCode;
	 String name;
	 String dob;
	 String doa;
	 Employee(int empCode,String name,String dob,String doa){
		 this.empCode=empCode;
		 this.name=name;
		 this.dob=dob;
		 this.doa=doa;
	 }
	 void display(int exp){
		 System.out.println();
		 System.out.println("Name:"+name);
		 System.out.println("DOB:"+dob);
		 System.out.println("DateofAppointment:"+doa);
		 System.out.println("Experience:"+exp+"years");
	}
}
public class S3Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		 try{
			 int code=sc.nextInt();
			 String name=sc.next();
			 System.out.println("Enter the dob and doa like(dd/mm/yyyy):");
			 String dob=sc.next();
			 String doa=sc.next();
			 if(code<=0){
				 throw new InvalidEmpNumberException("Invalid Employee Code...");
			 }
			 int birthYear=Integer.parseInt(dob.substring(6));
			 int joinYear=Integer.parseInt(doa.substring(6));
			 if(birthYear>=joinYear){
				 throw new InvalidDateOfJoinException("Invalid Date of Join...");
			 }
			 System.out.println("Enter the experience:");
			 int experience=sc.nextInt();
			 Employee e1=new Employee(code,name,dob,doa);
			 e1.display(experience);
		 }
		 catch(InvalidDateOfJoinException |InvalidEmpNumberException e){
			 System.out.println(e);
		 }
		 catch(Exception e){
			 System.out.println("Error:"+e);
		}
	}
}
