package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo5 {

	/// A collection represents a group of objects, known as its elements
	public static void main(String[] args) {
		Collection c1 = new ArrayList();

		c1.add(10);
		c1.add("chandu");
		c1.add(6.45f);
		c1.add("null");
		c1.add("java");
		c1.add(10);
		
		System.out.println(c1);

	}

}
