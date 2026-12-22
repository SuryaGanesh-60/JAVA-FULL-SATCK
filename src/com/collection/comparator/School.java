package com.collection.comparator;

public class School {
	
	int regno;
	String name;
	int marks;
	String teachername;
	int busno;
	double fee;
	
	//Constructors
	public School(int regno, String name, int marks, String teachername, int busno, double fee) {
		super();
		this.regno = regno;
		this.name = name;
		this.marks = marks;
		this.teachername = teachername;
		this.busno = busno;
		this.fee = fee;
	}

	@Override
	public String toString() {
		return "School [regno=" + regno + ", name=" + name + ", marks=" + marks + ", teachername=" + teachername
				+ ", busno=" + busno + ", fee=" + fee + "]";
	}
	
	
	
}
