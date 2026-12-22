package com.conditionalstatements;

import java.util.Scanner;

public class Test07 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		int reverse=0;
		int r=0;
		while(n>0) {
			r=n%10;
			n=n/10;
			reverse=reverse*10+r;
		}
		System.out.println("The reversed number is:"+reverse);
	}
}
