package com.arrays;

public class SubArray {

	public static void main(String[] args) {
		int arr[]= {5,-1,5,7,9,8};
		
		//int arr[]= {2,-1,4,5,3,-2,6,8,-9};
		
		int maxsum=arr[0];
		int currentsum=arr[0];
		
		for(int i=1;i<arr.length-1;i++) {
			
			currentsum=Math.max(arr[i],currentsum+arr[i]);
			maxsum=Math.max(maxsum, currentsum);
			System.out.println("maxsum is:" +maxsum);
		
		}

	}
}