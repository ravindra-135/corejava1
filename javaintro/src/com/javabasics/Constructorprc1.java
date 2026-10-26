package com.javabasics;

public class Constructorprc1 {
     
	String name;
	int age;
	
	Constructorprc1(){
		System.out.println("no args constructor is calling");
		name= "pavan";
		age= 34;
	}
	
	Constructorprc1(String name,int age){
		System.out.println("parameterised  constructor is calling");
	}
	
	public static void main(String[] args) {
	//	below object  is created with the help of default constructor,
	//But only when there is no other constructors
		Constructorprc1 c1= new  Constructorprc1();//object
		 c1.display();
		c1.name= "ravindra";
		c1.age = 45;
	    c1.display();
	    
	    Constructorprc1 c2= new  Constructorprc1("manu",18);
	    c2.display();
	    
	   
		
	}
	
	void display() {
		System.out.println("Name is: "+ name);
		System.out.println("Age is: "+ age);
	}
}
