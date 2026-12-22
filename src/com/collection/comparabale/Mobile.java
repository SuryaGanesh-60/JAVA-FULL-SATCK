package com.collection.comparabale;

public class Mobile implements Comparable<Mobile> {

	int Mobileid;
	String name;
	double price;
	int RAM;

	// Setter and Getters
	public int getMobileid() {
		return Mobileid;
	}

	public void setMobileid(int mobileid) {
		Mobileid = mobileid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getRAM() {
		return RAM;
	}

	public void setRAM(int rAM) {
		RAM = rAM;
	}

	// Constructors
	public Mobile(int mobileid, String name, double price, int rAM) {
		super();
		Mobileid = mobileid;
		this.name = name;
		this.price = price;
		RAM = rAM;
	}

	// Overriding the To string Method
	@Override
	public String toString() {
		return "Mobile [Mobileid=" + Mobileid + ", name=" + name + ", price=" + price + ", RAM=" + RAM + "]";
	}

	public int compareTo(Mobile f) {

		if (this.price > f.price) {
			return 1;
		} else if (this.price < f.price) {
			return -1;
		} else {
			return 0;
		}

	}
}
