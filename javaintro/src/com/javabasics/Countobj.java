package com.javabasics;

public class Countobj {
   
	static int count =0;
	
	Countobj() {
		
	   count++ ;
	
	}
	public static void main(String[] args) {
		 Countobj c1= new  Countobj();
		 Countobj c2= new  Countobj();
		 Countobj c3= new  Countobj();
		 
		 System.out.println("counting objects: "+count);
		
		 
	}

}
