package com.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MostOccuranceElementDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String str = sc.next();

		Map<Character, Integer> map = new HashMap<>();
		// System.out.println(map);

		char[] ch = str.toCharArray();

		for (char c : ch) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}

		}
		System.out.println(map);

	}
}
