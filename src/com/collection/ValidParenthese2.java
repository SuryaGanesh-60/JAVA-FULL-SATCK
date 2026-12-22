package com.collection;

import java.util.Stack;

public class ValidParenthese2 {

	public static void main(String[] args) {

		String str = "{}[]()";
		Stack<Character> s = new Stack<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == '(' || ch == '[' || ch == '{') {
				s.push(ch);
			} else if (ch == ')' || ch == ']' || ch == '}') {
				if (s.isEmpty()) {
					System.out.println(false);
					return;
				}
			}
			char top = s.pop();
			if ((ch == ')' && top != '(') || (ch == ']' && top != '[')|| (ch == '}' && top != '{')) {
				System.out.println(false);
				return;
			}
		}
		System.out.println(s.isEmpty());
	}
}
