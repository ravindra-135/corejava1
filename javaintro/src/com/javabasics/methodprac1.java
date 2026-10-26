package com.javabasics;

public class methodprac1 {
      static methodprac1 m1= new  methodprac1();
	void addition(int a,int b) {
		 int c= a+b;
		 
	   System.out.println("sum of number :"+ c);
		 m1.subtraction(60,50);
		
	}
	 void subtraction(int a,int c) {
		 
		 int d= a-c;
		 System.out.println("difference  of number :"+ d);
		 
		
	}
	 
	 
	 void multiplication(int a,int d) {
		 int f= a*d;
		 System.out.println("sum of number :"+ f);
		 
	 }
	 
		 void division(int a,int f) {
			 int g= a/f;
			System.out.println("sum of number :"+ g);
			 
			
		}
	
	
	
	
	public static void main(String[] args) {
		
		// methodprac1 m1= new  methodprac1();
		 m1.addition(30,20);
		
		
		
	}

}
