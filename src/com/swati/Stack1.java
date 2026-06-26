package com.swati;
import java.util.Stack;

public class Stack1 {
	
	public static void main (String[]args) {
		
		Stack<String> books = new Stack<String>();
		books.push("java");
		books.push("python");
		books.push("C++");
		
		System.out.println("Books in stack:" + books);
		//top book
		System.out.println("Top Book:" + books.peek());
		//remove book
		System.out.println("Removed books:" + books.pop());
		//remaining book
		System.out.println("Remaining books:" + books);


		
		
	}

}
