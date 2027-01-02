package com.multithreading;

class Thread1 extends Thread {
	Thread2 t2;

	@Override
	public void run() {

		for (int i = 0; i < 10; i++) {
			if (i == 5) {
				try {
					t2.join();
				} catch (InterruptedException e) {

					e.printStackTrace();
				}
			}

			System.out.println("Thraed1: " + i);

		}
	}

	public Thread1(Thread2 t2) {
		super();
		this.t2 = t2;
	}

}

class Thread2 extends Thread {
	
	 Thread3 t3;
	public Thread2(Thread3 t3) {
		this.t3 = t3;
	}

	@Override
	public void run() {

		for (int i = 10; i <20; i++) {
			
			if (i == 16) {
				try {
					t3.join();
				} catch (InterruptedException e) {

					e.printStackTrace();
				}
			}
			
			
			System.out.println("Thraed2: " + i);

		}
	}

}

class Thread3 extends Thread {

	@Override
	public void run() {
		this.getPriority();
		for (int i = 20; i <=30; i++) {
			System.out.println("Thraed3: " + i);

		}
	}

}

public class JoinMT {

	public static void main(String[] args) {
		Thread3 t3 = new Thread3();
		Thread2 t2 = new Thread2(t3);
		Thread1 t1 = new Thread1(t2);

		

		t1.start();
		t2.start();
		t3.start();

	}

}
