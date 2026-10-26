package com.javabasics;
/*
public class Student {
 static String collegeName;;
	String studentName;
    String studentID;	
	int studentMarks;
	
	public static void main(String[] args) {
		collegeName="vel Tech";
	     
     System.out.println("College Name: "+collegeName);
     
     
    // instance  data
     Student s1=new Student();
     s1.studentName="G Ravindra";
     s1.studentID= "U22EC135";
     s1.studentMarks=80;
     
     System.out.println("Student Name: "+s1.studentName);
     System.out.println("Student Id: "+s1.studentID);
     System.out.println("Student Marks: "+s1.studentMarks);
     
     
	}

}


	
	
	
}*/

// method usdersting pratice

public class Student {

	static Student call = new Student();

	void method6() {

		System.out.println(" welcome to method6");

	}

	static void method5() {
		call.method6();

		System.out.println(" welcome to method5");

	}

	void method4() {
		method5();
		System.out.println(" welcome to method4");

	}

	void method3() {
		// Student call = new Student(); very instance method we have creating a object
		// .now create a object in class using static keyword
		call.method4();
		System.out.println(" welcome to method3");

	}

	static void method2() {
		// Student call = new Student();

		System.out.println("hello everyone");
		call.method3();

		System.out.println(" welcome to method2");

	}

	
	
	static void method1() {
		method2();
		//call.method3();

		System.out.println(" welcome to method1");

	}

	public static void main(String[] args) {

		System.out.println("welcome to main method");

    method1();
    
 	//call.method4();

		System.out.println("main method ended here!!!!");

		
		
	}

}

// blocks pratice 

/*
 * class Student { // Student inst =new Student(); static {
 * 
 * System.out.println("static block 1 "); }
 * 
 * {
 * 
 * System.out.println("static block 2 "); }
 * 
 * 
 * 
 * public static void main(String[] args) { Student inst =new Student();
 * System.out.println("welcome to main method");
 * 
 * 
 * 
 * }
 * 
 * {
 * 
 * System.out.println("ended here!! "); }
 * 
 * }
 */
