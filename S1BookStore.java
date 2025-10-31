package com.selfPracticeappln;
import java.util.*;
public class S1BookStore {
	 static class Book{
		 String title;
		 int quantity;
		 double price;
		 Book(String title, int quantity,double price){
			 this.title=title;
			 this.quantity=quantity;
			 this.price=price;
		 }
		 public void display(){
			 System.out.println("Title:"+title+",Quantity:"+quantity+",Price:$"+price);
		 }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc=new Scanner(System.in);
		 Book[] books={
			new Book("JavaBasics",10,399.99),
			new Book("DataStructures",5,499.50),
			new Book("DesignPatterns",7,599.00)
		 };
		 System.out.println("Current Inventory:");
		 for(int i=0;i<books.length;i++){
			 System.out.print("Index"+i+":");
			 books[i].display();
		 }
		 System.out.println("\nUpdate Book Quantity");
		 int index=-1;
		 while(true){
			 try{
				 System.out.print("Enter the index of the book to update(0 to "+(books.length-1)+"):");
				 index=sc.nextInt();
				 books[index].display();
				 break;
			 }
			 catch(ArrayIndexOutOfBoundsException e){
				 System.out.println("Error:Invalid index! Please enter a valid index.");
			 }
			 catch(InputMismatchException e){
				 System.out.println("Error:Please enter a number for the index.");
				 sc.next();
			 }
		 }
		 int quantity=0;
		 while(true){
			 try{
				 System.out.print("Enter new quantity for the book:");
				 quantity=sc.nextInt();
				 break;
			 }
			 catch(InputMismatchException e){
				 System.out.println("Error:Quantity must be a valid integer.");
				 sc.next();
			 }
		 }
		 double price=0;
		 sc.nextLine();
		 while(true){
			 try{
				 System.out.print("Enter new price for the book:");
				 String priceInput=sc.nextLine();
				 price=Double.parseDouble(priceInput);
				 break;
			 }
			 catch(NumberFormatException e){
				 System.out.println("Error:Invalid price format.Please enter a valid decimal number.");
			 }
		 }
		 books[index].quantity=quantity;
		 books[index].price=price;
		 System.out.println("\nInventory Updated Successfully:");
		 books[index].display();
	}
}
