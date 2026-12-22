package com.methods;
// No return Type with Parameter
public class Methods02 {

	void main(String[] args) {
		System.out.println("Main Method Started");
		
		getStudentInfo("Chandu");
		getStudentInfo(22);
		getStudentInfo(630993373);
		getStudentSalary(300000);
		getCustomerId(23);
		getCustomerName("Sai");
		getCustomerSalary(20000);
		getAvgOfTwoNum(23,35);
		getSumOfThreeNum(23,35,56);
		getModuleOfNums(23,45);
		getRectangle(2,5);
		getCube(3);
		getFahren(30);
		getCelsis(45);
		GetGst(2000,18);
		System.out.println("Main method Ended");

	}
	void getStudentInfo(String name) {
		System.out.println("The Name is:" +name);
	}
	void getStudentInfo(int age) {
		System.out.println("The Age is:" +age);
	}
	void getStudentInfo(long phno) {
		System.out.println("The Mobile Number is:" +phno);
	}
	void getStudentSalary(int salary) {
		System.out.println("The Salary is" +salary);
	}
	void getCustomerId(int id) {
		System.out.println("The id is:"+id);
	}
	
	void getCustomerName(String name) {
		System.out.println("The customer Name:" +name);
	}
	void getCustomerSalary(int Sal) {
		System.out.println("The Customer Salary is:" +Sal);
	}
	
	void getAvgOfTwoNum(int a ,int b) {
		int avg =(a+b)/2;
		System.out.println("The Average of Two Numbers is:" +avg);
	}
	
	void getSumOfThreeNum(int a,int b,int c) {
		int sum= a+b+c;
		System.out.println("The Average Of Two NUmbers is:"+sum);
	}
	
	void getModuleOfNums(int a,int b) {
		int mod=a%b;
		System.out.println("The Modules of Two Numbers:"+mod);
	}
	
	void getRectangle(int l,int b) {
		int Area=l*b;
		System.out.println("Area of Rectangle is:" +Area);
	}
	void getCube(int n) {
		int area=n*n;
		System.out.println("The Area of Cube is:" +area);
	}
	
	void getFahren(int n) {
		int f=(n+9/5)+32;
		System.out.println("The FahreHeat is:" +f);
	}
	
	void getCelsis(int n) {
		int c=(n+5/9)+32;
		System.out.println("The Celsus is:" +c);
	}
	void GetGst(int p,int r) {
		int gst=(p*r)/100;
		System.out.println("The Gst is:" +gst);
	}
	
}
