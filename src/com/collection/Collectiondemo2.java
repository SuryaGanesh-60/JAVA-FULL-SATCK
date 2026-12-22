package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Collectiondemo2 {
	public static void main(String[] args) {

		Collection<Integer> nums = new ArrayList<Integer>();
		nums.add(10);
		nums.add(23);
		nums.add(10);
		nums.add(55);
		nums.add(9);
		nums.add(10);
		nums.add(34);
		nums.add(54);

		int even = 0;
		int odd = 0;

		for (Integer i : nums) {
			if (i % 2 == 0) {
				even++;
			} else {
				odd++;
			}
		}
		System.out.println("odd numbers:"+odd);
		System.out.println("even numbers:"+even);
	}

}
