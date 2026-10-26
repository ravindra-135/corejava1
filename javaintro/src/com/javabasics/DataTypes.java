package com.javabasics;

public class DataTypes {
 /* byte = 8 bites 
  * by default RHS numeric values are int
  * CE: type mismatch: cannot covert fron int to byte
  *-128,-127,-126.....0 1 2 3 4 5......126 127
  * 
  * */
  
   byte b= 127;// 127
   byte  b1=(byte )139;// -106 converting  int to byte will considered as explicit type.
   byte  b2= (byte)259; // 3 
   byte a=10;
   byte cal= (byte)(a+129);
   
   
   // 2 byte =16 bits= 2*15=-32767 to 32767.
	short s= 32767;
	short s1= (short) 32769; // expliciet type casting converting int to short.
	short s2= b2;// impiciet type casting converting byte to short.
	
	// 4 bytes= 32 bits = 2*31= -2147483648 to 2147483648.
	//   The literral 2147483648 of type  int is out of range.
	
	/* int i1 = (int)2147483648;we can not convert because of its range ,
	Suppose if we try to convert int out of range   to int we get error:  
	CE: type mismatch: cannot convert fron int to long
	*/
	
	  int i = 2147483647;
	  int i1 = (int)2147483648L;// expliciet  type casting. long to int

		// 8 bytes= 64 bits = 2*63= -9223372036854775807Lto 9223372036854775807L.
	  long l= 2147483648L;
	  long l1= 9223372036854775807l;
	  
	// By default RHS decimals values are double
	//so when we represent float we  must provide f or F as suffix.
	//CE: type mismatch: cannot convert from  double  to float
	// float f = 5.9; 4 byte = 32 bits
	  
	  float f = 5.8F;
      float f1= 55.567894F;
      float f2 =63382322622792736313830282784292273169F;
      
      double  d= 56.5432456738D;
      
 // char = 2 bytes = -32767 +32767 = 65535----> 0 to 65535
      char c= 'R';
      char c1= 120;
      char c2 = '\u0020';// uni-code values or hexa char values.
      char c3= '\u0040';// space for char
      char c4= 543; // we have only 0 to 127  called normal char  if we have to enter out of range like 128... it proves the gen character
      
 // boolen  
      boolean boo= true;
      boolean boo1=false;
      
      
      
	public static void main(String[] args) {
		DataTypes d1=new DataTypes();
       System.out.println(d1.b);
       System.out.println(d1.b1);
       System.out.println(d1.b2);
       
       
       System.out.println(d1.s);
       System.out.println(d1.s1);
       System.out.println(d1.s2);
       
       System.out.println(d1.i);
       System.out.println(d1.i1);
       
       System.out.println(d1.l);
       System.out.println(d1.l1);
       
       System.out.println(d1.f);
       System.out.println(d1.f1);
       System.out.println(d1.f2);
       System.out.println(d1.d);
       
        System.out.println(d1.c);
        System.out.println(d1.c1);
        System.out.println(d1.c2);
        System.out.println(d1.c3);
       
       
         System.out.println(d1.boo);
         System.out.println(d1.boo1);
       
       
         System.out.println(d1.cal);
         
		

	}

}
