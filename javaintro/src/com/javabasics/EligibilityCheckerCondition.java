package com.javabasics;

import java.util.Scanner;

public class EligibilityCheckerCondition {
	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter your age: ");
		int age =sc.nextInt();
		
		System.out.println("Your graduation is Completed or Not?: ");
		boolean graduated =sc.nextBoolean();
		
		System.out.println("DO you know java ? if know Enter TRUE or Otherwise Enter FALSE");
        boolean Javaknowledge = sc.nextBoolean();
        
        System.out.println("DO you know SQL? if know Enter TRUE or Otherwise Enter FALSE");
        boolean SQLknowledge = sc.nextBoolean();

		if(age>=21 && age<=35 && !graduated && (Javaknowledge||SQLknowledge)){
			System.out.println("Congratulation,You are Eligibile for interview.");
		}else
			System.out.println("your are not Eligible for this job.");
		
		
	}
	
}
