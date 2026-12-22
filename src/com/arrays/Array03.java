package com.arrays;

//Write a program to print even numbers in an array
public class Array03 {

	public static void main(String[] args) {
		int n[]= {1,3,4,5,6,6,7,8,12,34,56,78};
		
		System.out.println("Even numbers are:");
		for(int i=0;i<n.length;i++) {
			if (n[i] % 2 == 0) {
				System.out.println(n[i]);
			}
		}
		System.out.println("odd numbers are:");
		for(int i=0;i<n.length;i++) {
			if (n[i] % 2 == 1) {
				System.out.println(n[i]);
			}
		}
		
	}
}
