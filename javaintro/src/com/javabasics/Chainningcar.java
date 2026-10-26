package com.javabasics;

public class Chainningcar  {

    String brand;
    String model;
    String engine;
    String fuelType;
    int seatingCapacity;
    double price;
    String color;

    // 1. No-argument constructor
    Chainningcar() {
           }

    // 2. Two-argument constructor
    Chainningcar(String brand, String model) {
        this(brand, model, "2.8L", "Diesel");
    }

    // 3. Four-argument constructor
    Chainningcar(String brand, String model, String engine, String fuelType) {
        this(brand, model, engine, fuelType, 7, 4000000, "White");
    }

    // 4. Full constructor
    Chainningcar(String brand, String model, String engine,
        String fuelType, int seatingCapacity,
        double price, String color) {

        this.brand = brand;
        this.model = model;
        this.engine = engine;
        this.fuelType = fuelType;
        this.seatingCapacity = seatingCapacity;
        this.price = price;
        this.color = color;
    }

    // Method to display details
    void displayDetails() {

        System.out.println("Brand           : " + brand);
        System.out.println("Model           : " + model);
        System.out.println("Engine          : " + engine);
        System.out.println("Fuel Type       : " + fuelType);
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Price           : " + price);
        System.out.println("Color           : " + color);
        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {

        // Object using no-argument constructor
    	Chainningcar c1 = new Chainningcar("Toyota", "Fortuner");

        // Object using 2-argument constructor
    	Chainningcar c2 = new Chainningcar("Hyundai", "Creta");

        // Object using 4-argument constructor
    	Chainningcar  c3 = new Chainningcar("Honda", "City", "1.8L", "Petrol");

        // Object using full constructor
    	Chainningcar  c4 = new Chainningcar(
                "BMW",
                "X5",
                "3.0L",
                "Petrol",
                5,
                8500000,
                "Black"
        );

        System.out.println("CAR 1 DETAILS");
        c1.displayDetails();

        System.out.println("CAR 2 DETAILS");
        c2.displayDetails();

        System.out.println("CAR 3 DETAILS");
        c3.displayDetails();

        System.out.println("CAR 4 DETAILS");
        c4.displayDetails();
    }
}
