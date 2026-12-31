package com.multithreading;

/**
1.Create two threads:
Thread 1 prints even numbers from 2 to 20.
Thread 2 prints odd numbers from 1 to 19.*/

// USING THREAD CLASS
	class EvenNum extends Thread {

	    public void run() {
	        for (int i = 2; i <= 20; i += 2) {
	            System.out.println("Even: " + i);
	        }
	    }
	}

	class OddNum extends Thread {

	    public void run() {
	        for (int i = 1; i <= 19; i += 2) {
	            System.out.println("Odd: " + i);
	        }
	    }
	}

	public class OddEvenThread {
	    public static void main(String[] args) {

	        EvenNum e = new EvenNum();
	        OddNum o = new OddNum();

	       e.start();
	        o.start();
	    }
	}
	

