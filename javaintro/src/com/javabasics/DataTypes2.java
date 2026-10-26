package com.javabasics;

import java.math.BigInteger;
import java.math.BigDecimal;

class Dog{
	
	String name;
	 Dog(String name){
		 this.name=name;
	 }
}

class Cat{
	String name1;
	Cat( String name1){
		this. name1=name1;
	}
}



public class DataTypes2 {
	
String str = "Ravindra";
String str1 = new   String();// object constructor but ther is no error it will execute
String str2 =  new String("Ravindra");


//ERROR1: BigInteger bi1= 100; we cannot convert  int into BigInteger.

//ERROR2: Here get error because of The constructor BigInteger() is undefined
//BigInteger bi1= new BigInteger(); .

//we insert the value in big integer constructor only string value .
BigInteger bi1= new BigInteger("99999373627229292899191929"); 
BigInteger bi2= new BigInteger("1000"); 

/* ERROR3: suppose we are adding class object get error,
 * The operator + is undefined for the argument type(s) java.math.BigInteger.
//System.out.println(data.bi1+data.bi2);
 
 SOLUTION : USING SUMMERY  METHODS WE CAN SLOVE THIS PROBLEM
 */

BigDecimal bd1;
//***************************WRPPER OBJECTS *******************************************

///int-----integer  using Auto-boxing while convert premitive DT into wrapper DT.
Integer i1 = 100;
///integer-----int  using Auto-Unboxing while convert wrapper DT into premitive  DT.
int un=i1;

//creating a constructor for wrapper object
// The constructor Integer(String) is deprecated since version 9
//Integer i2 = new Integer("629379");

//Integer i3 = new Integer(629372990);// it will work 
Integer i5=100;
Integer i6=100;

Integer i7=200;
Integer i8=200;

Integer i9=50;
Integer i10=100;



Float f2 = 23F;;

Character c1 = 'R';
Character c2 = 127;
//Character c3 = '/u0023'
Boolean boo = true;
int be= 0x7ad041f3;
	
//******************************USER DEFINED OBJECT DATA TYPE*****************************
   Dog d = new Dog("TOMMY");
   Cat c = new Cat(" tiny");
   
	public static void main(String[] args) {
		
		
		 System.out.println(" main method started ");
		 DataTypes2  data =  new DataTypes2();
		 System.out.println(data.bi1);
		 System.out.println(data.bi2 );
		 
		 
		// ADDING method  :
		 System.out.println( data.bi1.add(data.bi2));
		 
		// here str + str will be work
		 System.out.println(data.str2+data.str1);
		 
		 System.out.println(data.i1);
		 System.out.println(data.un);
		 
		// System.out.println(data.i2);
		// System.out.println(data.i3);
         
		 System.out.println(data.c1);
		 System.out.println(data.f2);
		 
		 System.out.println(data.d.name);
        System.out.println(data.c.name1);
		
        
/*-- 128 TO 127-----> INTERNALLY ITS TAKING THE SAME ADDRESS
 * IF THE VALUE ARE MORE THAN 127 THEN FOR EVERY VALUE ITS CREATING  NEW OBJ WILL CONSIDER AS
 * WRAPPER CACHING
 * == OPERATOR CHECKS THE VAALUE IF THE DATA IS PDT
 * == OPERATOR CHECKS THE ADDRESS IF THE DATA IS ODT
 */
        Integer i5=100;
        System.out.println( System.identityHashCode(i5));//622488023
        Integer i6=100;
        System.out.println( System.identityHashCode(i6));//622488023
         System.out.println(i5 == i6);
         
         
		 Integer i7=200;
		 System.out.println( System.identityHashCode(i7));//1933863327
		 Integer i8=200;
		 System.out.println( System.identityHashCode(i8));//112810359
	        


	     System.out.println(data.i7 == data.i8);
	     Integer i9=50;
	     Integer i10=100;

	     
	     System.out.println(data.i9== data.i10);
		 
		 
		 
	}
	

}
