package com.javabasics;

public class Bankaccount {
	
	static  int AccountNOGenreator= 123456;
   
	int AccountNumber;
    String AccountHolderName;
    float Balance ;
    
    {
    	
    
    	AccountNOGenreator++;
    	
    }
    
    void call() {
    	
    	 System.out.println(AccountNumber);
 	    System.out.println(AccountHolderName);
 	    System.out.println(Balance);
 		
    	
    	
    };


	public static void main(String[] args) {
		Bankaccount b1=new Bankaccount();
	 
		   
		b1.AccountNumber= AccountNOGenreator;
	    b1. AccountHolderName= "ravindra";
	    b1.Balance= 50000 ;
	    
	   b1. call();
	 
		
	    
	    Bankaccount b2=new Bankaccount();
		 
	    b2.AccountNumber= AccountNOGenreator;
 	    b2. AccountHolderName= "govindha";
 	    b2.Balance= 60000 ;
	b2.call();
	    
	    
		
		
	}

}
