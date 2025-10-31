package com.selfPracticeappln;
import java.util.*;

class Invoice{
	 int num;
	 String des;
	 int qty;
	 double price;
	 Invoice(int num,String des,int qty,double price){
		 this.num=num;
		 this.des=des;
		 this.qty=qty;
		 this.price=price;
	 }
	 void display(){
	 System.out.println("InvoiceCreatedSuccessfully:");
	 System.out.println("PartNumber:"+num);
	 System.out.println("Description:"+des);
	 System.out.println("Quantity:"+qty);
	 System.out.println("Priceper item:₹"+price);
	 }
}

public class S5Grocery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		 try{
		 System.out.print("Enter Part Number:");
		 int num=sc.nextInt();
		 System.out.print("Enter Description:");
		 String des=sc.next();
		 System.out.print("Enter Quantity:");
		 int qty=sc.nextInt();
		 System.out.print("EnterPrice:");
		 double price=sc.nextDouble();
		 if(num<=0) {
			 throw new InputMismatchException("Part number must be greater than 0.");
		 }
		 if(des.trim().isEmpty()) {
			 throw new InputMismatchException("Description can't be empty.");
		 }
		 if(qty<=0||price<=0) {
			 throw new InputMismatchException("Quantity and price must be greater than 0.");
		 }
		 Invoice s1=new Invoice(num,des,qty,price);
		 s1.display();
		 }
		 catch(InputMismatchException e){
			 System.out.println("InputError:"+e.getMessage());
		 }
		 catch(Exception e){
			 System.out.println("UnexpectedError:"+e);
		 }
	}
}
