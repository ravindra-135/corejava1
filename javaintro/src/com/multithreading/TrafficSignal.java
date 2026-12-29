package com.multithreading;

public class TrafficSignal extends Thread  {
///Create a Java program to simulate a traffic signal using multithreading. 
/// Display Red (5 sec), Yellow (2 sec), and Green (5 sec) in sequence by using the Thread.sleep() method.
///Print each signal before pausing for its specified duration.
	public static void main(String[] args) {
		
		 TrafficSignal ts = new  TrafficSignal();
		 ts.start();
	}
	 public void run() {
	   try {
		   

               System.out.println("RED SIGNAL");
               Thread.sleep(5000);

               System.out.println("YELLOW SIGNAL");
               Thread.sleep(2000);

               System.out.println("GREEN SIGNAL");
               Thread.sleep(5000);

           
	   }catch(InterruptedException e) {
		   System.out.println(e.toString());
	   }
	}

}
