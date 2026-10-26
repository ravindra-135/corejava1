package com.javabasics;
import java.util.Scanner;
public class Constructorchain1 {


	int studentId;
	String studentName;
	String course;
	int age;
	
	Constructorchain1(){
		this(0,"unknown");
		System.out.println("no arg constuctor called ");
	}
	
   Constructorchain1(int StudentId,String StudentName){
		this(StudentId,StudentName,"ECE",20);
	}
   Constructorchain1(int StudentId,String StudentName,String Course, int Age){
		
		
		   this.studentId = StudentId;
	        this.studentName = StudentName;
	        this.course = Course;
	        this.age = Age;
		
	}
	
	public static void main(String[] args) {
		Constructorchain1 c1= new Constructorchain1();
		
		   Scanner sc= new Scanner(System.in);
	   System.out.println("ENTER THE STUDENT ID : ");
	  sc.nextInt();


	    System.out.println("ENTER THE STUDENT NAME : ");
	   sc.next();
	    
	    System.out.println("ENTER THE COURSE : ");
	   sc.next();
	    
	    System.out.println("ENTER THE AGE: ");
	    sc.nextInt();
	    
        c1.display();
	}
	
	void display() {
     System.out.println("Id of the sudent : "+studentId);
     System.out.println("Name of the sudent : "+studentName);
		
     System.out.println("Course of the sudent : "+course);
		
     System.out.println("Age of the sudent : "+age);
		
		
	}

}
