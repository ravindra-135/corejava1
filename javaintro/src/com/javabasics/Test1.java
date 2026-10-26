package com.javabasics;

public class Test1 {

	static int count = 0;

	static {
		System.out.println("static  block  ");
		count++;
		
	}
	
	
	{
		System.out.println("instance block  ");
		count++;
	}

	public static void main(String[] args) {
	     Test1 t2 = new Test1();
		  
	     Test1 t3 = new Test1();
	     Test1 t4= new Test1();
	     

		System.out.println("main method ");
		System.out.println("count object : " + count);

	}

}

//write a program and create static block and instance block , program should return count of objects created in main method 
