
package com.javabasics;




class Hellojava {
	static int counturyID;// declaration
	static String counturyName;

	int jerseyNumber = 92;
	String playerName = "unknown";

	/**
	 * 
	 */
	public static void main(String[] args) {

		System.out.println("welcome to indian cricket team");
// instalization the static  values
		Hellojava.counturyID = 91;
		counturyName = "INDIA";

// static variables assigning values
		System.out.println("COUNTURY ID:   " + counturyID);
		System.out.println("COUNTURY NAME:  " + counturyName);
// instance variables in static feild 
// object creation to run the instance variables

		Hellojava classy = new Hellojava();

// instalization the static  values 
// cricketer1
		classy.jerseyNumber = 01;
		classy.playerName = "KL RAHUL";

		System.out.println("PLATER JERSEY NUMBER: " + classy.jerseyNumber);
		System.out.println("PLAYER NAME: " + classy.playerName);

		Hellojava vk = new Hellojava();

// cricketer2
		System.out.println("COUNTURY ID:   " + counturyID);
		System.out.println("COUNTURY NAME: " + counturyName);
		vk.jerseyNumber = 18;
		vk.playerName = "virat kohli";

		System.out.println("PLATER JERSEY NUMBER:  " + vk.jerseyNumber);
		System.out.println("PLAYER NAME:  " + vk.playerName);

		Hellojava boom = new Hellojava();

// cricketer  3
		System.out.println("COUNTURY ID :  " + counturyID);
		System.out.println("COUNTURY NAME: " + counturyName);
		boom.jerseyNumber = 11;
		boom.playerName = "jasprit bumrah";

		System.out.println("PLATER JERSEY NUMBER: " + boom.jerseyNumber);
		System.out.println("PLAYER NAME:  " + boom.playerName);

	}

}















