package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class GroupAnagrams {

	public static void main(String[] args) {
		String [] array = {"eat","tea","tan","ate","nat","bat"} ;
		
		HashMap<String, ArrayList<String>>  map = new HashMap<>();
		
		for(String word :array) {
			
			char [] ch = word.toCharArray();
			
			Arrays.sort(ch);
			
			String key = new String(ch);
			
			if(!map.containsKey(key)) {
				 map.put(key, new ArrayList<>());
			}
			map.get(key).add(word);
		}
		 System.out.println(map.values());
		
		
		
	}

}
