package com.javabasics;

class Vehicle{
	String brand;
	int price ;
	
	Vehicle(String brand,int price){
		
		this.brand=brand;
		this.price=price;
		System.out.println("supper class ");
	}
}





public class Superofclass {
	String model;
	Superofclass(String brand, int price,String model) {
		super();
		this.model=model;
		System.out.println(brand);
		System.out.println(price);
		System.out.println(model);
		System.out.println("child  class ");
	}
	
	
	public static void main(String[] args) {
		
		
		Superofclass s2 = new Superofclass("toyata",3000000,"rush");

	   
	}
	
	
}
