package com.exception;

import java.io.File;
import java.io.IOException;

public class ExceptionDemo3 {

	public static void main(String[] args)  {
		
		File f=new File("C:\\Users\\kcssu\\OneDrive\\Desktop\\Test\\test1.txt");
		
		//f.createNewFile(); //Unhandled exception type IOException
		try {
			f.createNewFile();
		}catch(IOException e){
			System.err.println(e.getMessage());
			e.printStackTrace();
		}

	}

}
