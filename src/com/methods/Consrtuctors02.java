package com.methods;

public class Consrtuctors02 {
	
	String name;
	String Coursename;
	int Stid;
	int Marks;
	
	// no arg constructor 
	Consrtuctors02(){
		name="Chandu";
		Coursename="Java Full Stack";
		Stid=101;
		Marks=75;
		System.out.println("----------------------------------");
	}
	
	// Parameterized Constructor
	Consrtuctors02(String name,String Coursename,int Stid,int Marks){
		System.out.println("----------------------------------");
		System.out.println("Parameterized Constructor called");
		this.name=name;
		this.Coursename=Coursename;
		this.Stid=Stid;
		this.Marks=Marks;
	}
	
	public static void main(String[] args) {
		
		// The object is called with the help of Default Constructor
		Consrtuctors02 c1 = new Consrtuctors02();
		c1.StudentInfo();
		
		Consrtuctors02 c2 = new Consrtuctors02();
		c2.name="Sai";
		c2.StudentInfo();
		
		Consrtuctors02 c3=new Consrtuctors02("Sai Chandu","Python Full Stack",23,100);
		c3.StudentInfo();
	}
	void StudentInfo() {
		System.out.println("The name is:"+name);
		System.out.println("The CourseName is:"+Coursename);
		System.out.println("The Studentid is:"+Stid);
		System.out.println("The Marks is:"+Marks); 
	}
}
