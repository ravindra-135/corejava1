package com.javabasics;

import java.util.Scanner;

public class NumberClassificationConditions {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in );
	   System.out.println("Enter the number: ");
	    int n=sc.nextInt();
	    if(n==0) {
	    	System.out.println("Zero");
	    }
	    else if(n>0 && n%2==0){
		   System.out.println("positive  and Even");
	    }
		else if(n>0 && n%2!=0){
			   System.out.println("positive  and odd");
	   }
		else if(n<0 && n%2==0){
			   System.out.println("Negative  and Even");
		}
	    else if(n<0 && n%2!=0){
				   System.out.println("Negative  and odd");
       
	}

	}
}


