package com.javabasics;

import java.util.Scanner;

public class ElectricityBillCondition {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your electricity bill :");
		int units=sc.nextInt();
		if(units<0) {
			System.err.println("Invaild input");
		}else if (units>=0 && units<=100) {
			System.out.println("Low Consuption");
		}else if (units>=101 && units<=300) {
			System.out.println("Medium Consuption");
		}else if (units>=301 && units<=500) {
			System.out.println("High Consuption");
		}else {
			System.out.println("Very High Consuption !!!!");
		}
		
		
	}

}
