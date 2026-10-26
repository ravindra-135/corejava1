package com.javabasics;

public class Literalprac2 {
	
	public static void main(String[] args) {
//FLOAT LITERALS
		
		float f1= 150;
		float f2= 162F;
		float f3= 150.7F;
	//	float f4= 150.4; we cannot convert from double to float
		float f5= 0150.5F;
		float f6= 0132;
		float f7= 0x346F;
		//float f8 = 0x34.6F; Invaild hexa literal number
		//float f7= 0x346.6;  Invaild hexa literal number
		
		
// CHAR LITERALS :
		
		 char c1= 'R';
		 char c2= 45;
		 char c3= '\uabfa';// morethan 127 characters called as jenk characters 
		 char c4 = '\u0040';

		 
// BOOLEAN LITERALS:
		 
		 boolean flag= true;
		 boolean flag1= false;
		 if(flag1) {
			 System.out.println("hello");
		 }else {
			 System.out.println("bye");
		 }
// NULL literals 
		 String s1 =null;
		 System.out.println(s1);
		 
// STRING  literals 
		 String str ="RAVINDRA";
		 System.out.println(str);
		 
		 
		System.out.println(f1);
		System.out.println(f2);
		System.out.println(f3);
		//System.out.println(f4);
		System.out.println(f6);
		System.out.println(f7);
	//	System.out.println(f8);
	//	System.out.println(f9);
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		
		
      
	}

}
