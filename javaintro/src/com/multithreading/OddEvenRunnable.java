package com.multithreading;

/**
1.Create two threads:
Thread 1 prints even numbers from 2 to 20.
Thread 2 prints odd numbers from 1 to 19.*/

// USING RUNNABLE INTERFACE :

class Even implements Runnable{
	    public void run() {
	        for (int i = 2; i <= 20; i += 2) {
	            System.out.println("Even: " + i);
	        }
	    }
	}

	class Odd implements Runnable {

	    public void run() {
	        for (int i = 1; i <= 19; i += 2) {
	            System.out.println("Odd: " + i);
	        }
	    }
	}

	public class  OddEvenRunnable{
	    public static void main(String[] args) {

	        Even e = new Even();
	        Odd o = new Odd();

	        Thread t1 = new Thread(e);
	        Thread t2 = new Thread(o);

	        t1.start();
	        t2.start();
	    }
	}


