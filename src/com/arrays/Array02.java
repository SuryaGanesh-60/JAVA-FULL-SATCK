package com.arrays;


//Write a program to print the names 
public class Array02 {

	public static void main(String[] args) {
		String[] names=new String[5];
		names[0]="Sai";
		names[1]="chandu";
		names[2]="chandu";
		names[3]="Rajesh";
		names[4]="NagaSai";
		
		for(int i=0;i<names.length;i++) {
			System.out.println(names[i]);
		}
		
		
		System.out.println("For Each Loop");
		for(String n:names) {
			System.out.println(n);
		}
	}

}
