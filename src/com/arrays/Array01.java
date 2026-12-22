package com.arrays;


//Write a program to print 10 student ages...
public class Array01 {

	public static void main(String[] args) {
		
		//Declaration
		int[] ages;
		
		//Creation
		ages=new int[5];
		
		
		//Initialization
		ages[0]=22;
		ages[1]=26;
		ages[2]=24;
		ages[3]=26;
		ages[4]=27;
		
		//Representation..
		
		System.out.println(ages[0]);
		System.out.println(ages[1]);
		System.out.println(ages[2]);
		System.out.println(ages[3]);
		System.out.println(ages[4]);
		
		//With for loop
		System.out.println("For Loop Representation");
		for(int i=0;i<ages.length;i++) {
			System.out.println(ages[i]);
		}
		
		//for each loop
		System.out.println("For each Loop Representation");
		for(int a:ages) {
			System.out.println(a);
		}
		

	}

}
