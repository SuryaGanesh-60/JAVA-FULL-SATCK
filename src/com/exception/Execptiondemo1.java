package com.exception;

import java.util.Scanner;

public class Execptiondemo1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		String s1=sc.nextLine();
		System.out.println("Enter a number:");
		String s2=sc.nextLine();
		
		try {
			int a=Integer.parseInt(s1);
			int b=Integer.parseInt(s2);
			int result=a/b;
			System.out.println("Division by zero..."+result);
		}
		catch(NumberFormatException e) {
			System.err.println("NUmber format is wrong...");
		}
		catch(ArithmeticException e) {
			System.err.println("Cannot divided by zero...");
		}
		int[] arr= {10,20,30,40,50};
		System.out.println("Enter the index:");
		int index=sc.nextInt();
		try {
			System.out.println("Array elements is "+arr[index]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.err.println("invalid array index declared");
		}
		sc.close();
	}

}
