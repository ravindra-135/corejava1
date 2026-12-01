package com.javabasics;

import java.util.Scanner;

public class RestaurantBillCase {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        String yn;

	        do {
	            // Display menu
	            System.out.println("\n===== RESTAURANT MENU =====");
	            System.out.println("1. Pizza     - Rs.200");
	            System.out.println("2. Burger    - Rs.120");
	            System.out.println("3. Sandwich  - Rs.80");
	            System.out.println("4. Coffee    - Rs.60");
	            System.out.println("===========================");

	            // Get menu choice
	            System.out.print("Enter your choice (1-4): ");
	            int choice = sc.nextInt();
	        if (choice >= 1 && choice <= 4) {
	            int price=0;
	            String item = "";

	            // Select item and price
	            switch (choice) {
	                case 1 -> {
	                    item = "Pizza";
	                    price = 200;
	                }
	                case 2 -> {
	                    item = "Burger";
	                    price = 120;
	                }
	                case 3 -> {
	                    item = "Sandwich";
	                    price = 80;
	                }
	                case 4 -> {
	                    item = "Coffee";
	                    price = 60;
	                }
	                
	            }

	            // Validate choice and quantity
	           

	                System.out.print("Enter quantity: ");
	                int quantity = sc.nextInt();

	                if (quantity > 0) {
	                    int total = price * quantity;

	                    System.out.println("\n===== BILL =====");
	                    System.out.println("Item: " + item);
	                    System.out.println("Price per item: Rs." + price);
	                    System.out.println("Quantity: " + quantity);
	                    System.out.println("Total bill: Rs." + total);
	                    System.out.println("================");
	                    
	                } else {
	                    System.out.println(
	                        "Invalid quantity! Enter a positive number."
	                    );
	                }
	            }else {
	                System.out.println("Invalid menu choice! Select 1-4.");
	            }

	            // Ask whether to continue
	            System.out.print("Do you want to order again? (y/n): ");
	            yn = sc.next();

	        } while (yn.equalsIgnoreCase("y"));

	        System.out.println("Thank you for visiting!");

	        sc.close();
	}

}
