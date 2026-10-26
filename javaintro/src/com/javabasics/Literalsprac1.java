package com.javabasics;

public class Literalsprac1 {

// DECIMAL LITERAL--BASE IS 10:  0 T0 9
	int  a=100;
	int  a1=10;//decimal literals
	
//OCTAL LITERAL----BASE 8 : 0 TO 7;
	
// WHENEVRE THE NUM START WITH 0 WILL CONSIDERED AS OCTAL LITERALS	
	int  a2=0100;// this is not decimal literal
	/*this one does not give the actual value because   of it CALUCLATE LIKE,
	 * suppose values is 0542----0 *8*3 +5 *8*2+ 4 *8+*1+ 2 *8*0 = 354
	 */
	int o1= 0123;
	int o2= 0572;
//int O3=O786; ERREOR: BECAUSE THE GIVEN LITERAL IS 0786 IS OUT OF RANGE,ACTUAL RANGE IS 0 TO 7 
	

// HEXA DECIMAL-- TO BASE IS 16: 0  to 9 AND a-f or A-F;
	/*A/a=10 B/b=11.....F/f=15
	 * WHENEVRE THE NUM START WITH 0X WILL CONSIDERED AS HEXA DECIMAL LITERALS	
	 */

	int hd1=0x123;// 3*16*2 +2 * 16* 1+1*16*0
	int hd2=0x1a1b;
	int hd3=0xDaD;
//	int hd4=0xcar; ERROR :given literal is out of range ;
	
	
// BINARY -- TO BASE IS 2: 0  and ;
	
	int bi=0b10101011;//128 64 32 16 8 4 2 1---calaulates only 1's
	int bi1=0b1011;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Literalsprac1 l1= new  Literalsprac1();
     System.out.println(l1.a1);
	 System.out.println(l1.a2);
	 System.out.println(l1.o2);
	 System.out.println(l1.o1);
	 System.out.println(l1.hd1);
	 System.out.println(l1.bi);
	 System.out.println(l1.bi1);
	 System.out.println(l1.hd2);
	}
}


