package com.javabasics;

/*
 *. ATM Withdrawal System

Given balance, withdrawAmount, and pinCorrect:
If the PIN is incorrect, print "Incorrect PIN".
Otherwise, check whether the withdrawal amount is positive.
If positive, check whether the balance is sufficient.
If sufficient, check whether the withdrawal amount is a multiple of 100.
Print the appropriate message for each situation.
Use nested if-else statements.*/

import java.util.Scanner;

public class AtmWithdrawAmtConditions {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entre the balance :");
		double balance = sc.nextDouble();
		System.out.println("Entre the withdraw amount :");
		double withamt = sc.nextDouble();
		System.out.println("Entre the correct pin : ");
		boolean pin = sc.nextBoolean();

		if (pin) {
			if (withamt > 0) {
				

				if (balance >= withamt) {

					if (withamt % 100 == 0) {
						System.out.println("withdrawl sucessfull");
						System.out.println("remaining balance: " + (balance - withamt));
					} else {
						System.out.println("withdraw amount must multiply of 100 ");
					}
				} else {
					System.out.println("insufficent Balance  ");
				}
			} else {
				System.out.println("check amount is in negative,invaild amount  ");
			}
		} else {
			System.out.println("Incorrect pin ,Try again");
		}

	}
}
