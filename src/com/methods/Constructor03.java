package com.methods;

public class Constructor03 {
	int carid;
	String model;
	double price;
	String quality;
	int modelnum;
	
	Constructor03(int carid,String model,double price,String quality,int modelnum) {
		System.out.println("Constructor is called");
		this.carid=carid;
		this.model=model;
		this.price=price;
		this.quality=quality;
		this.modelnum=modelnum;
		
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		
//		Constructor03 c1= new Constructor03();
//		c1.carid=2345;
//		c1.model="Tata";
//		c1.price=2000000.00;
//		c1.quality="steel";
//		c1.modelnum= 2367;
//		c1.CarInfo();
		
		Constructor03 c2=new Constructor03(2456,"kia",200000.00,"iron",4578);
		c2.CarInfo();
		System.out.println("Main method ended");

	}
	void CarInfo() {
		System.out.println("The CarId is:" +carid);
		System.out.println("The model is:" +model);
		System.out.println("The price is:" +price);
		System.out.println("The quality is:" +quality);
		System.out.println("The modelnum is:" +modelnum);
	}
}
