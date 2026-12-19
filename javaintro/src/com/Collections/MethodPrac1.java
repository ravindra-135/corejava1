package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class MethodPrac1 {

	public static void main(String[] args) {
/// add(),addAll(),clear();	
	/*	Collection<String> batch78 = new ArrayList();
		
		batch78.add("pavan");
		batch78.add("ravindra");
		batch78.add("ram");
		batch78.add("balu");
		batch78.add("hemanth");
		
		ArrayList<String> batch79 = new ArrayList();
		
		batch79.add("abhi");
		batch79.add("sahith");
		batch79.add("swamy");
		batch79.add("abhishay");
		batch79.add("rahul");
		System.out.println(batch78);
		System.out.println(batch79.addAll(batch78));
		System.out.println(batch79);
		
		batch79.clear();
		System.out.println(batch79);
		System.out.println(batch78);
		
		*/
/// add(index,element),contains(),equals,isEmpty(),size(),hashcode(),iterator().

		ArrayList<Integer> num = new ArrayList();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		
		ArrayList<Integer> list1 = new ArrayList();
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		
		
		ArrayList<Integer> list2= new ArrayList();
		list2.add(10);
		list2.add(20);
		list2.add(30);
		list2.add(30);
		
	// suppose we want to REPLACE the any index based element means use add(index,element)
			num.add(3,70);
			System.out.println(num);// [10, 20, 30, 70, 40, 50, 60]
		
	// Checks whether element exists or not
			
			System.out.println(num.contains(10));//true
			System.out.println(num.contains(80));// false
			
	//Equals :Compares list contents and order
			
			/// Rule 1: If two objects are equal according to equals(), they must have the same hashCode().

			
			System.out.println(list1.equals(list2)); // suppose u have same hashcode on both lists:True
			System.out.println(list1.equals(list2)); //suppose u have diff hashcode on both lists: false
			
// HAScode :returns an integer hash value for an object.
         
			/// Rule 2: If two objects have the same hash code, they are not necessarily equal.
		
			list1.hashCode();
			System.out.println(list1.hashCode());
			
			String s1 = "FB";
			String s2 = "Ea";
//			/// For a two-character String:
///hash = (firstCharacter \times 31) + secondCharacter => (70 * 31) + 66 = 2236
           // For single charcter :
			/// hash = 0*31+ haskyvalue of charcter(66)



			System.out.println(s1.hashCode()); // 2236
			System.out.println(s2.hashCode());// 2236

			System.out.println(s1.equals(s2));  /// Both produce the same hash code, but the characters are different.

                                                ///This is called a Hash Collision. 
			
/// for interger:

			ArrayList<Integer> list = new ArrayList<>();

			list.add(100);
			list.add(100);
			list.add(200);
			
			
				Integer a = 100;
				Integer b = 100;
				Integer c = 200;
	/// Each Java class can have its own implementation of hashCode().	
				System.out.println(a.hashCode() );//100
				System.out.println(b.hashCode() );//100
				System.out.println(c.hashCode() );//200
				
		System.out.println(list.hashCode());// Hash Collision : 31*1+first value--> 31 * 1+100 =131 
		                                    //31 * 131 + 100 = 4161 ,31 * 4161 + 100 = 129191;
		
				
				
				System.out.println(a.hashCode() == b.hashCode());
				System.out.println(a.hashCode() == c.hashCode());
				System.out.println(a.equals(b));

		
				                          
			
	}
	

}
