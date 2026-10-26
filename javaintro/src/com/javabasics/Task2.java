package com.javabasics;

public class Task2 {

	public static void main(String[] args) {
		int TotalBalance = 100;
		int PencilCost=7;
		
		int  totalPencils=TotalBalance/PencilCost;
		System.out.println("Total pencils: "+totalPencils);
		
		int RemainingBalance=TotalBalance-PencilCost*totalPencils;
		
		System.out.println("Remaining Balamce: "+RemainingBalance);
		
		

	}

}
