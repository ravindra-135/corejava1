package com.javabasics;
//Create a method that accepts two numbers and prints the greater number.
public class Methodtasks {
//Create a method that accepts two numbers and prints the greater number.
	static void greater(int a,int b) {
	   int  gre;
	   if(a > b) {
		   System.out.println("greater number "+(gre = a));
		   
	   }else {
		   System.out.println( gre = b);
	   }
		   
	}

	static void Integer(int a) {
		   int  inte ;
		   if(a == 2) {
			   System.out.println("greater number "+(inte = a));
		   }
			else if(a==-2) {
				 System.out.println("greater number "+(inte  = a));
		}else {
			   System.out.println( inte = a);
		   }
			   
		}



//Create a method to print your name.
	static  void greek(String name ,int age) {
		System.out.println("MY NAME IS "+name);
		System.out.println("MY AGE IS  "+age);
		
		
	}
	
	
	public static void main(String[] args) {
		greater( 5,4);
		greek("Ravindra",21);
		Integer(0);
	}
	

}
