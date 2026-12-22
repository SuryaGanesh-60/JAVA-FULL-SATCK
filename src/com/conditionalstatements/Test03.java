package com.conditionalstatements;

import java.util.Scanner;
//write a program to print the factors of a number
public class Test03 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Given Number:");
		int n=sc.nextInt();
		findfactor(n);
		
	}
	static void findfactor(int n) {
		for(int i=1; i<n/2; i++) {
			if(n%i==0) {
				System.out.print(i +"  ");
			}
		}
		System.out.println(n);
	}

}
