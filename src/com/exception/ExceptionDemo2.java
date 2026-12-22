package com.exception;

public class ExceptionDemo2 {

	public static void main(String[] args) {
		try {
			System.out.println("try-1");
			System.out.println(10/0);
		}
		catch(ArithmeticException e){
			System.out.println("catch-1");
		}
		catch(Exception e1){
			System.out.println("catch-2");
		}

	}

}
