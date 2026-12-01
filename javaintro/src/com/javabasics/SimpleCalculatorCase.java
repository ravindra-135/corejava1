package com.javabasics;

import java.util.Scanner;

/*
 * Create a simple calculator using switch.
1. Take two numbers from the user.
2. Ask the user to enter an operator: +, -, *, or /.
3. Use switch to perform the selected operation.
4. Print the result.
5. Use default for an invalid operator.
6. For division, check whether the second number is zero before dividing.*/
public class SimpleCalculatorCase {

	public static void main(String[] args) {
	    Scanner sc= new Scanner(System.in);
	    String  yn;
	    do {
	    System.out.println("Enter the  a value : ");
	    int a = sc.nextInt();
	    System.out.println("Enter the  b value : ");
	    int b =sc.nextInt();	  
	    System.out.println("Choose the required Operators(+,-,*,/,%): ");
	    char op=sc.next().charAt(0);
	   int  result =0;
	    switch(op) {
	    case '+' -> result=a+b;
	   
	    case '-' -> result=a-b;
	    
	    case '*' -> result=a*b;
	    
	    case '/' ->{
	    if(b!=0) {
	    	result=a/b;
	    }else {
	    	System.out.println("Cannot divide by zero");
	    }
	    }
	    
	    
	    case '%' -> {
		    if(b!=0) { result=a%b;
		    }else {
		    	System.out.println("Cannot calculate remainder with zero");
		    }
		    }
	    
	  
	    }
	    System.out.println( result);
	    System.out.println("If you want to continous this operations?(y/n)");
	     yn=sc.next();
	    
	    } while(yn.equalsIgnoreCase("y")); 
	    
	    	System.out.println("calculation Closed");
	    	sc.close();
	    
	
	}

}
