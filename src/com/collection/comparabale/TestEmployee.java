package com.collection.comparabale;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1, "Srikanth", 10000.00, "Software");
		Employee e2 = new Employee(2, "Rahul", 25000.00, "Testing");
		Employee e3 = new Employee(3, "Chandu", 18000.00, "HR");
		Employee e4 = new Employee(4, "Priya", 30000.00, "Software");
		Employee e5 = new Employee(5, "Kiran", 15000.00, "Finance");
		Employee e6 = new Employee(6, "Sneha", 22000.00, "Testing");
		Employee e7 = new Employee(7, "Arjun", 28000.00, "Software");
		Employee e8 = new Employee(8, "Divya", 12000.00, "HR");
		Employee e9 = new Employee(9, "Vikram", 35000.00, "Finance");
		Employee e10 = new Employee(10, "Anusha", 20000.00, "Software");
		
		List<Employee> l=new ArrayList<>();
		l.add(e1);
		l.add(e2);
		l.add(e3);
		l.add(e4);
		l.add(e5);
		l.add(e6);
		l.add(e7);
		l.add(e8);
		l.add(e9);
		l.add(e10);
	
		Collections.sort(l);
		
		for(Employee s:l) {
			System.out.println(s);
		}
		
	}

}
