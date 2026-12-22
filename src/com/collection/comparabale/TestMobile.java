package com.collection.comparabale;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		
		Mobile m1 = new Mobile(2043, "Samsung", 10000.00, 2);
		Mobile m2 = new Mobile(2044, "Apple", 80000.00, 5);
		Mobile m3 = new Mobile(2045, "OnePlus", 35000.00, 3);
		Mobile m4 = new Mobile(2046, "Vivo", 15000.00, 4);
		Mobile m5 = new Mobile(2047, "Oppo", 20000.00, 2);
		Mobile m6 = new Mobile(2048, "Realme", 12000.00, 6);
		Mobile m7 = new Mobile(2049, "Redmi", 9000.00, 3);
		Mobile m8 = new Mobile(2050, "Nothing", 30000.00, 4);
		Mobile m9 = new Mobile(2051, "Motorola", 18000.00, 2);
		Mobile m10 = new Mobile(2052, "Google Pixel", 60000.00, 5);
		
		List<Mobile>m=new ArrayList<>();
		
		m.add(m1);
		m.add(m2);
		m.add(m3);
		m.add(m4);
		m.add(m5);
		m.add(m6);
		m.add(m7);
		m.add(m8);
		m.add(m9);
		m.add(m10);
		
		Collections.sort(m);
		
		
		for(Mobile e:m) {
			System.out.println(e);
		}
	}

}
