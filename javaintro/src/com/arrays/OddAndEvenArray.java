package com.arrays;

public class OddAndEvenArray {

	public static void main(String[] args) {
		
// decleartion and creating in one line
		
		//int [] numbers = new int [];
		
		int [] arr = {10,20,40,35,47};// instend of new  we can write in  { 12,1,21,3,78  }
		System.out.println(arr);// gives the address od given arr([I@2b2fa4f7).
		
// print the odd and even numer based on arr .
		
// using each for loop
	/*	for(int num:arr) {
			if(num%2==0) {
				
				System.out.println("EVEN NUMBER OF GIVEN REQUIREMENT:"+num);
			}
		
			else if(num%2!=0) {
				System.out.println("odd NUMBER OF GIVEN REQUIREMENT:"+num);
			}
			
		}*/
// using normal for loop 
		int count1=0;
		int count2=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				count1++;
				System.out.println("EVEN NUMBER OF GIVEN REQUIREMENT:"+arr[i]);
			}
					
			else if(arr[i]%2!=0) {
				System.out.println("odd NUMBER OF GIVEN REQUIREMENT:"+arr[i]);
				count2++;
			}
			
		}
		System.out.println("Count of Even numbers "+count1);
		System.out.println("Count of ODD numbers "+count2);
	}

}
