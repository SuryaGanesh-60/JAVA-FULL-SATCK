package com.arrays;

//Write a program to print min and max of an array...
public class Array05 {

	public static void main(String[] args) {

		int[] numbers = { 7, 3, 5, 6, 1, 66, 77, 99 };

		int min = numbers[0];
		int max = numbers[0];

		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] < min) {
				min = numbers[i];
			} else if (numbers[i] > max) {
				max = numbers[i];
			}
		}

		// For Each loop

		for (int n : numbers) {
			if (n < min) {
				min = n;
			} else if (n > max) {
				max = n;
			}
		}

		System.out.println("Minimum Number is:" + min);
		System.out.println("Minimum Number is:" + max);

	}

}
