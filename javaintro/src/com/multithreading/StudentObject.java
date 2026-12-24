package com.multithreading;

public class StudentObject extends Thread {
      
	 int std_no;
	 String std_name;
	 double std_percentage;
	StudentObject(int std_no, String std_name, double std_percentage){
		this.std_no= std_no;
		this.std_name = std_name;
		this.std_percentage= std_percentage;
		
	}
	public static void main(String[] args) {
		
		StudentObject s1= new StudentObject(1, "Ravindra", 79);
		StudentObject s2= new StudentObject(2, "balaje", 90);
		StudentObject s3= new StudentObject(3, "kowshik", 105);
		
		s1.start();
		s2.start();
		s3.start();
	
		
		
		
	}
	
	@Override
	public void run() {
		System.out.println(std_no+" "+std_name+" "+ std_percentage);
	}
	

}
