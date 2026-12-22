package com.collection;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<String> s = new Stack<>();
		s.push("HTML");
		s.push("JAVA");
		s.push("SQL");

		System.out.println("After Inserting:" + s);

		int undo = 1;
		for (int i = 1; i <= undo; i++) {
			if (!s.isEmpty()) {
				s.pop();
			}
		}
		System.out.println("After Removing:"+s);
	}

}
