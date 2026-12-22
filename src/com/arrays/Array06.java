package com.arrays;

public class Array06 {

	public static void main(String[] args) {
		int arr[][] = { { 1, 2 }, { 2, 10 }, { 3, 9 }, { 5, 8 } };

//		System.out.println(Arrays.deepToString(arr));

		for (int i = 0; i < arr.length; i++) {

			int start = arr[i][1];
			int end = arr[i][0];
			int flag = 0;

			for (int j = 0; j < arr[i].length; j++) {
				if (i != j) {
					int start1 = arr[j][1];
					int end2 = arr[j][0];

					if (start <= start1 && end >= end2) {
						flag = 1;
						break;
					}

				}
			}
			System.out.println(flag);
		}

	}

}
