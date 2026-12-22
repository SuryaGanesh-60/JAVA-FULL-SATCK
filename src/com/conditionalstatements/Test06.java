package com.conditionalstatements;

import java.util.Scanner;

public class Test06 {

	public static void main(String[] args) {
		Scanner sc =new Scanner (System.in);
		System.out.println("Enter the Number:");
		long n=sc.nextLong();
		int Digitscount=0;
		while(n>0) {
			n=n/10;
			Digitscount++;
		}
		System.out.println("The digits count is:"+Digitscount);
	}
	
}
