package com.javabasics;

public class Chainingconstrutor1 {
	
	String Brand;
	String Model;
	String Processor;
	byte Ram;
	short Storage;
	double Price;
	String operatingSystem;
	
	Chainingconstrutor1(){
	  this("IQOO"," IQOO Z6 PRO");
	}
    Chainingconstrutor1(String Brand , String Model){
  		this (Brand,Model,"SNAPDRAGON-756", (byte) 8);
  		
  	}
    
    Chainingconstrutor1(String Brand , String Model,String Processor , byte Ram  ){
  		this (Brand,Model,Processor,Ram, (short) 128 ,30000.0,"Android");
  		
  		
  	}
    
    Chainingconstrutor1(String Brand , String Model,String  Processor , byte Ram, 
    		short Storage,double Price,String operatingSystem ){
    	
  		this.Brand=Brand;
  		this.Model=Model;
  		this. Processor= Processor;
  		this.Ram=Ram;
  		this.Storage=Storage;
  		this.Price=Price;
  		this.operatingSystem =operatingSystem ;
  		
  	}
    
  	
	
	public static void main(String[] args) {
		Chainingconstrutor1 c1= new Chainingconstrutor1();	
		
		System.out.println("**********************MOBILE SPECIFICATIONS**************************");
		
		
		Chainingconstrutor1 c2= new Chainingconstrutor1("IQOO",	" IQOO Z6 PRO");	
		c2.phoneDetails();
	}
	
	
	void phoneDetails() {
		System.out.println("BRAND NAME : "+ Brand);
		System.out.println("MODEL  NAME : "+ Model);
		System.out.println("PROCESSOR NAME : "+Processor);
		System.out.println("RAM OF MOBILE: "+ Ram);
		System.out.println("STORAGE  OF MOBILE: "+ Storage);
		System.out.println("PRICE  OF MOBILE: "+ Price);
		System.out.println(" OPERATING SYSTEM : "+ operatingSystem);
		
		
	}
	}
	
	

