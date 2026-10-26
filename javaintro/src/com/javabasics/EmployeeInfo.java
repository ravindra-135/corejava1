package com.javabasics;

public class EmployeeInfo {

	int EmployeeId ;
	byte Age;
	double EmployeeSalary;
    char EmployeeGrade;
    float YearOfExperience;
    boolean EmployeeActive;
    short NumberOfLeaves;
    long PhoneNumber;
    
    void call() {
    	  
	    
  	  System.out.println("Employee Id :"+EmployeeId );
  	  System.out.println("Employee Age :"+Age );
  	  System.out.println("Employee Salary :"+EmployeeSalary);
  	  System.out.println("Employee Grade :"+EmployeeGrade);
  	  System.out.println("Year Of Experience :"+YearOfExperience);
  	  System.out.println("Employee Active :"+EmployeeActive);
  	  System.out.println("Number Of Leaves : "+NumberOfLeaves);
  	  System.out.println("Employee Phone Number :"+PhoneNumber);
    }
	
	public static void main(String[] args) {
		 EmployeeInfo e1= new  EmployeeInfo();
	
		e1.EmployeeId = 2347;
		e1. Age=26;
		e1. EmployeeSalary = 500000;
	   e1. EmployeeGrade= 'B';
	    e1.YearOfExperience= 3.5f;
	    e1.EmployeeActive= true;
	    e1. NumberOfLeaves = 10;
	    e1. PhoneNumber= 9963592360L;
	    
	    e1.call();
	    
	    
	 System.out.println("********************another employee details*********************");
	 
	 
		e1.EmployeeId = 8843;
		e1. Age=30;
		e1. EmployeeSalary = 800000;
	   e1. EmployeeGrade= 'A';
	    e1.YearOfExperience= 6f;
	    e1.EmployeeActive= true;
	    e1. NumberOfLeaves = 15;
	    e1. PhoneNumber= 9014189466L;
	  e1.call();
	}

}
