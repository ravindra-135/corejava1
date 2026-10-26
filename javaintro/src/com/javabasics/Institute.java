package com.javabasics;

public class Institute {
   
// static
	static String TrainerName1;
	static String TrainerName2;
	
// instance 
	String EmployeeName;
	String EmployeeId;
	String EmployeeDesignation;
	
	void display() {
		System.out.println("***********TRAINERS NAMES**********");

		System.out.println("TRAINER1 NAME: "+ TrainerName1);
		System.out.println("TRAINER2 NAME: "+ TrainerName2);
         
		System.out.println("***********EMPLOYEE DETAILS**********");

		System.out.println(" Employee Id: "+EmployeeId );
		System.out.println(" Employee Name: "+EmployeeName);
		System.out.println(" Employee Designation: "+EmployeeDesignation );
		
	}
	
	public static void main(String[] args) {
	System.out.println("welcome to V cube institute");
	
	TrainerName1="srikanth";
	TrainerName2="viswanath";
	
	Institute employe= new Institute();
	
	employe.EmployeeId ="E101";
	employe.EmployeeName ="pavan";
	employe.EmployeeDesignation ="java";
	
	employe.display();
	
	
	
Institute employe1= new Institute();
	
	employe1.EmployeeId ="E102";
	employe1.EmployeeName ="koushik";
	employe1.EmployeeDesignation ="java";
	employe1.display();
	

	}
	

}
