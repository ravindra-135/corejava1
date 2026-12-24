package com.Collections;

import java.util.Stack;

/**
 * Write a Java program that uses the Stack class to simulate an undo operation.
 *  Push each entered word onto the stack, then remove the most recently entered word using pop(). 
 *  Display the remaining words.
Input Words: Java, SQL, HTML
Undo: 1
Output : [Java, SQL]
 * */
public class UndoOperation {

	public static void main(String[] args) {
		
		Stack<String> undo= new Stack<String>();
		undo.push("java");
		undo.push("Sql");
		undo.push("HTML");
		
		System.out.println(undo);// [java, Sql, HTML]
		
		undo.pop();
		System.out.println(undo);// o/p: Removed HTML Word
		

	}

}



/// Real-world application: Suppose you have 10,000 customer email addresses in an ArrayList and want 
/// to remove duplicates. You can create a HashSet from that list.













