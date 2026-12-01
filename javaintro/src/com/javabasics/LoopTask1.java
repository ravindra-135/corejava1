package com.javabasics;

import java.util.Scanner;

// .Write a Java program to find the sum of all numbers from 1 to N that are divisible by both 3 and 5 using a for loop.
public class LoopTask1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the n number:");
		int n = sc.nextInt();
		int count = 0;
		for (int i = 1; i <= n; i++) {

			if (i % 3 == 0 && i % 5 == 0) {
				System.out.println("Fizz-Buzz");
				count++;
			} else if (i % 3 == 0) {
				System.out.println("buzz");
				
			} else if (i % 5 == 0) {
				System.out.println("fizz");
				
			}

		}
		System.out.println("count of fizz-buzz :"+count);
		

	}

}
