package com.collection.comparabale;

public class Employee implements Comparable<Employee> {

	int eid;
	String name;
	double salary;
	String job;

	public Employee(int eid, String name, double salary, String job) {
		super();
		this.eid = eid;
		this.name = name;
		this.salary = salary;
		this.job = job;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", salary=" + salary + ", job=" + job + "]";
	}

	public int compareTo(Employee e) {
		if (this.eid < e.eid) {
			return -1;
		} else if (this.eid > e.eid) {
			return 1;
		}
		return 0;
	}
}
