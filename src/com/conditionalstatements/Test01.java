package com.conditionalstatements;

import java.util.Scanner;
//Check whether a given number is even or odd.
public class Test01 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		
		if(num %2 == 0) {
			System.out.println("the number is even number");
		}
		else {
			System.out.println("the number is odd number ");
		}
	}

}
