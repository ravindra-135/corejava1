package com.multithreading;

public class BasicML extends Thread{

	public static void main(String[] args) {
		BasicML m =  new BasicML();
		m.start();
	
		
		for(int i =1; i<=10;i++) {
			System.out.println(i);
		}
		
		
	 
		

	}
	@Override
	public void run() {
		for(int i =1; i<=10;i++) {
			System.out.println(i);
		}
		
	}
}
