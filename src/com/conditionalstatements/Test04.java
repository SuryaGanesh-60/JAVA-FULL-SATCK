package com.conditionalstatements;

import java.util.Scanner;

//Write a program to print the factorial of a number
public class Test04 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int result=factorial1(n);
		System.out.println("Factorial is:"+result);
	}
	static int factorial1(int n) {
		
		int fact=1;
		for(int i=n;i>=1;i--) {
			fact=fact*i;
		}
		return fact;
		
	}
}
