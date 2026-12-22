package com.collection.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestSchool {

	public static void main(String[] args) {

		School s1 = new School(221, "Sai", 990, "Srikanth", 9, 100000.00);
		School s2 = new School(222, "Ravi", 991, "Kiran", 10, 120000.00);
		School s3 = new School(223, "Chandu", 992, "Mahesh", 8, 90000.00);
		School s4 = new School(224, "Suresh", 993, "Ramesh", 7, 85000.00);
		School s5 = new School(225, "Priya", 994, "Lakshmi", 9, 110000.00);
		School s6 = new School(226, "Kavya", 995, "Srinivas", 6, 75000.00);
		School s7 = new School(227, "Arjun", 996, "Venkat", 8, 95000.00);
		School s8 = new School(228, "Rahul", 997, "Prasad", 10, 130000.00);
		School s9 = new School(229, "Manoj", 998, "Raju", 7, 80000.00);
		School s10 = new School(230, "Deepika", 999, "Mohan", 9, 105000.00);

		List<School> s = new ArrayList<>();

		s.add(s1);
		s.add(s2);
		s.add(s3);
		s.add(s4);
		s.add(s5);
		s.add(s6);
		s.add(s7);
		s.add(s8);
		s.add(s9);
		s.add(s10);

		Comparator<School> c = new Comparator<School>() {

			@Override
			public int compare(School o1, School o2) {
				if (o1.fee < o2.fee) {
					return 1;
				} else if (o1.fee > o2.fee) {
					return -1;
				}

				return 0;
			}
		};

		Collections.sort(s,c);

		for (School f : s) {

			System.out.println(f);
		}

	}

}
