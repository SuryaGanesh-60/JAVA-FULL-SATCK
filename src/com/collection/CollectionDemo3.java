package com.collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionDemo3 {

	public static void main(String[] args) {
		
		Collection<Integer> nums1=new ArrayList<>();
		
		nums1.add(10);
		nums1.add(20);
		nums1.add(30);
		nums1.add(40);
		nums1.add(50);
		nums1.add(60);
		
		Collection<Integer> nums2=new ArrayList<>();
		
		nums2.add(10);
		nums2.add(20);
		nums2.add(30);
		nums2.add(40);
		nums2.add(80);
		nums2.add(60);
		
		Collection<Integer> nums3=new ArrayList<>();
		
		nums3.addAll(nums1);
		nums3.addAll(nums2);
		
		System.out.println(nums3);
		
		
	}

}
