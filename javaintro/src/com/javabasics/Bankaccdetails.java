package com.javabasics;

public class Bankaccdetails {
    
	long accNumber;
	String customerName;      
	String accType;
	double Balance;
	
Bankaccdetails(long accNumber, String customerName, String accType, double balance) {
		
		this.accNumber = accNumber;
		this.customerName = customerName;
		this.accType = accType;
		Balance = balance;
	}
	
	public static void main(String[] args) {
	// parameterized Constructors	
		Bankaccdetails b1=new Bankaccdetails(203945762,"Ravindra","saving account",30000);
		b1.bankinfo();

		Bankaccdetails b2=new Bankaccdetails(192033474,"pavan","current account ",200000);
		b2.bankinfo();

	}

	
	void bankinfo() {
		System.out.println("ACCOUNT NUMBER: "+ accNumber);
		System.out.println("CUSTOMER NAME : "+ customerName);
		System.out.println("ACCOUNT TYPE: "+ accType);
		System.out.println("BALANCE  : "+ Balance );
	}

	 
		
         
	

}
