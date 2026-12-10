package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
/*
 * -add Integer elements into array list then iterate the elements 
 * while iterating find the count of even numbers and odd numbers */
public class ArrayListPrac1 {

	public static void main(String[] args) {
		
			Collection<Integer> num =  new ArrayList<>();
			
			num.add(1);
			num.add(2);
			num.add(3);
			num.add(4);
			num.add(5);
			num.add(6);
			num.add(7);
			num.add(8);
			num.add(9);
			num.add(10);
			
		Iterator<Integer> itr= num.iterator();
		int countEven= 0;
		int countOdd=0;
		while(itr.hasNext()) {
			int run= itr.next();
			if(run%2==0) {
				countEven++;
			}
			else {
				countOdd++;
			}
			
			
			
		}
		System.out.println("even NUmber Count:"+countEven);
		System.out.println("odd NUmber Count:"+countOdd);
			
	
		

	}

}
