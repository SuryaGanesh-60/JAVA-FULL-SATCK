package com.conditionalstatements;

import java.util.Scanner;

//Check whether a number is positive or negative.
public class Test02 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		
		if(num>=0) {
			System.out.println("The number is positive number");
		}else
		{
			System.out.println(" The number is negative number");
		}
	}

}
