package com.conditionalstatements;

import java.util.Scanner;

//Write a program to check whether a number is perfect or not
public class Test05 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Given Number:");
		int n=sc.nextInt();
		boolean status=isperfect(n);
		if(status) {
			System.out.println("The given number is perfect number");
		}else {
			System.out.println("The given number is not perfect");
		}
	}
	static boolean isperfect(int n){
		boolean status=false;
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(sum==n) {
			status=true;
		}
		return status;
	}
}
