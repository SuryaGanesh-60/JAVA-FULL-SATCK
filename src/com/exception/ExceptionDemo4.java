package com.exception;

import java.io.FileReader;
import java.io.IOException;

public class ExceptionDemo4 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		//Unhandled exception type FileNotFoundException
		FileReader fr=new FileReader("C:\\Users\\kcssu\\OneDrive\\Desktop\\Test\\text.txt");
		
		int i= fr.read();
		while(i!=-1) {
			System.out.print((char)i);
			i=fr.read();
			Thread.sleep(100);
		}

	}

}
