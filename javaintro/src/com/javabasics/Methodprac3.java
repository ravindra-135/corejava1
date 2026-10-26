package com.javabasics;

import java.util.Scanner;
public class Methodprac3 {
	
	static Methodprac3 m1 =new Methodprac3();
	//we have to create each method on scanner object instand creating a every obj we have to kepp static to scanner object
	static Scanner sc =new Scanner(System.in);
	
	
//Create a void method that accepts a person's age and prints the age.
	static void getAge(byte age) {
		System.out.println("My age is :"+age);
		
	}
//Create a void method that accepts a year and prints the year.
	void getYear(short y) {
		System.out.println("My Year is : "+y);
	}
	
//Create a void method that accepts two integers and prints their multiplication.
	void multi(int a, int b) {
		System.out.println("product odf two numbers : " +a*b);
	}
		
//Create a void method that accepts a large number and prints it.
	void phoneNumber(long ph) {
		System.out.println("my mobile number is : ");
		
	}
// Create a void method that accepts a student's percentage and prints it.
	void getStudentPercentage(float p ) {
		System.out.println("Student Percentage : "+ p+"%");
	}

// Create a void method that accepts two decimal numbers and prints their sum.
	void getFee(double f) {
		System.out.println("stuent  tution fee "+f);
		
	}
// Create a void method that accepts a character and prints the character.
	
	void getGender(char c) {
		System.out.println("Gendre is "+c);
	}
// Create a void method that accepts a boolean value and prints the value.
	
	void getPassOrFail(boolean f) {
		System.out.println("student pass oo fail : "+f);
	}
// Create a void method that accepts quantity (int) and price (double) and prints the total price.
	void getQuantityAndPrice(int q,double p) {
		System.out.println("quantity of the product: "+ q);
		System.out.println("price  of the product: "+ p);
	}

// Create a void method that accepts a character and a boolean value and prints both values.
	void getCharAndBool(char c,boolean b) {
		System.out.println("In Your name first charcter "+ c);
		System.out.println(" if char is given: "+ b);
	}
// create a method usinge sting class 
 static void getFullName(String n) {
	 System.out.println(" My Name is : "+ n);
	 
 }
	
	public static void main(String[] args) {
		
		System.out.println("ENTER YOUR Full name :");
		String  fn= sc.next();
		
		System.out.println("ENTER YOUR AGE :");
		byte age= sc.nextByte();
		System.out.println("ENTER YOUR year :");
		
		 short year=sc.nextShort();
		 System.out.println("ENTER YOUR  A VALUE1: ");
		 int val1=sc.nextInt();
		 System.out.println("ENTER YOUR  A VALUE2: ");
		 int val2=sc.nextInt();
		 System.out.println("ENTER YOUR  MOBILE NUMBER: ");
		 long ph= sc.nextLong();
		 System.out.println("ENTER STUDENT PECENTAGE : ");
		 float sp=sc.nextFloat();
		 System.out.println("ENTER TUTION FEE OF STUDENT: ");
		 double fee=sc.nextDouble();
		 System.out.println("ENTER  STUDENT GENDER: ");
		 char gen=sc.next().charAt(0);// chaining
		 System.out.println("ENTER  pass or fail ");
		 boolean boo=sc.nextBoolean();
		 System.out.println("ENTER TEH QUANTITY OF PRODUCT: ");
		 int quan=sc.nextInt();
		 System.out.println("ENTER  THE PRICE OF THE PRODUCT:  ");
		 double pri=sc.nextDouble();
		 
		 System.out.println("ENTER YOUR FIRST LETTER  OF YOUR NAME : ");
		 char ch=sc.next().charAt(0);
		 System.out.println(" ENTER IF ENTER THE CHAR SAY 'YES' OR 'NO' :  ");
		 boolean bool=sc.nextBoolean();
		 
		getFullName(fn); 
		getAge(age);
		m1.getYear(year);
		m1.phoneNumber(ph);
		m1.getFee(fee);
		m1.getGender(gen);
		m1.getCharAndBool(ch,bool);
		m1.getStudentPercentage(sp);
		m1.getPassOrFail(boo);
		m1.getQuantityAndPrice(quan,pri);
		m1.multi(val1,val2);
		

	}

}
