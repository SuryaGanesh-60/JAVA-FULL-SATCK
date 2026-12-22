package com.conditionalstatements;

import java.util.Scanner;

public class Test08 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		int rev=flag1(n);
		if(n==rev) {
			System.out.println("The given number is palindrome");
		}else {
			System.out.println("The given number is not palindrome");
		}
	}
	static int flag1(int n) {
		int reverse=0; 
		while(n>0) {
		int	r=n%10;
			n=n/10;
			reverse=reverse * 10 +r;
		}
		return reverse;
	}
}
