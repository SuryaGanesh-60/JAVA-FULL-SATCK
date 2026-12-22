package com.arrays;

//Write a program to print sum and avg of student marks
public class Array04 {

	public static void main(String[] args) {
		int marks[]= {98,95,96,97,89,60};
		
		int sum=0;
		int avg=0;
		
		for(int i=0;i<marks.length;i++) {
			sum=sum+marks[i];
		}
		avg=sum/marks.length;
		System.out.println("Sum is:"+sum);
		System.out.println("Avg is:"+avg);
	}
}
