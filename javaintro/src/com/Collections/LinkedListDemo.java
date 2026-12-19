package com.Collections;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

///write a Java program to reverse a given number by storing 
/// its digits in a LinkedList and then reversing the list manually.

public class LinkedListDemo {

	public static void main(String[] args) {
	  LinkedList<Integer> list = new LinkedList<Integer>();
       
	  list.add(10);
	  list.add(30);
	  list.add(20);
	  list.add(60);
	  list.add(40);
	  
	  list.sort(null);
	 
	  System.out.println(list);
	  int left = 0;
      int right = list.size()-1;
      
      while(left<=right) {
    	  
    	 int temp = list.get(left);
    	 list.set(left,list.get(right));
    	 list.set(right, temp);
    	 
    	 left++;
    	 right--;
    	  
      }
      System.out.println(list);
	  
	  
	}

}
