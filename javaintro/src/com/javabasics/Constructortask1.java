package com.javabasics;

public class Constructortask1 {
     
	Constructortask1(){
	 System.out.println("helllo everyone!!!!");// no-arg constructor
		 
	 }
	 
	 // instance & static variable  
      static String name = "ravi";
	   int age= 23;
	   
	  // instance block------------ always first if we have other constructor	   
	 {
		 System.out.println("PAVAN PICHI PUKU");
	 }
	 
	
	
	
	public static void main(String[] args) {
		 System.out.println(name );
		 
	 Constructortask1 c=new  Constructortask1();//default 
	 //System.out.println(name );
	 
	 System.out.println(c.age );
	 
	 
	 
	 
		 
		  

	}

}
