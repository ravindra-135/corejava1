package com.javabasics;

public class Bankaccount2 {
 static int Balance =1000;
 
 static void deposite(int amount) {
	  Balance=Balance+amount;
	System.out.println("deposit amount id  :"+ Balance );
	 
 }
 static void withdrawl(int amount) {
		Balance=Balance-amount;
		System.out.println("Withdrawl amount id  :"+ Balance );
		 
	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		deposite(500);
		withdrawl(300);
		
	System.out.println("Final balance is : "+ Balance);
		 
		
	}

}
