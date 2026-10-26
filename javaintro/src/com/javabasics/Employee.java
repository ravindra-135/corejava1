package com.javabasics;

class Address{
	
	String flat="sri sai";
	String plot = "256";
	String city = "HYD";
	String street = "Road no1";
	
	
}
public class Employee {
	int eid =123;
	String name="Ravindra";
	Address address=new Address();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Employee e= new  Employee();
         System.out.println(e.eid);
         System.out.println(e.name);
         System.out.println(e.address.flat);
         System.out.println(e.address.plot);
         System.out.println(e.address.city);
         //System.out.println(e.address.flat);
     	
	}
	}


