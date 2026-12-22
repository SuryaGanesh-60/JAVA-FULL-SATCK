package com.methods;

import java.util.Scanner;

public class Methods01 {

	void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("The employee is:");
		String ename = sc.nextLine();

		System.out.println("The dept is:");
		String dname = sc.nextLine();

		System.out.println("The Salary is:");
		double sal = sc.nextDouble();

		System.out.println("The Phone Number is:");
		long ph = sc.nextLong();

		System.out.println("The location is:");
		sc.nextLine();
		String loc = sc.nextLine();

		System.out.println("The Card Number is:");
		long car = sc.nextLong();

		System.out.println("Enter a First Number:");
		int a = sc.nextInt();

		System.out.println("Enter second number:");
		int b = sc.nextInt();

//		System.out.println("The Addition of two numbers is:");
//        getAdd(a, b);

		getEmployeeName(ename);
		getEmployeeDept(dname);
		getEmployeeSalary(sal);
		getEmployeePhoneNumber(ph);
		getEmployeeLocation(loc);
		getEmployeeDebitCard(car);
		getAdd(10, 20);
		getSub(10, 20);
		getMul(5, 25);

	}

	void getEmployeeName(String name) {
		System.out.println("The employee name:" + name);
	}

	void getEmployeeDept(String name) {
		System.out.println("The Depatment is:" + name);
	}

	void getEmployeeSalary(double salary) {
		System.out.println("The Salary is:" + salary);
	}

	void getEmployeePhoneNumber(long phone) {
		System.out.println("The Phone Number:" + phone);
	}

	void getEmployeeLocation(String location) {
		System.out.println("The Employee Location:" + location);
	}

	void getEmployeeDebitCard(long card) {
		System.out.println("The Employee Credit Number:" + card);
	}

	void getAdd(int a, int b) {
		System.out.println("the Addition of two numbers:" + (a + b));
	}

	void getSub(int a, int b) {
		System.out.println("the Subtract of two numbers:" + (a - b));
	}

	void getMul(int a, int b) {
		System.out.println("the product of two numbers:" + (a * b));
	}
}