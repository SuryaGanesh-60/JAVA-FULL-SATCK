package com.methods;

public class Constrcutor01 {
	 static int count=0;
	
	Constrcutor01(){
		count++;
	}
	
	public static void main(String[] args) {
		
		Constrcutor01 c1=new Constrcutor01();
		Constrcutor01 c2=new Constrcutor01();
		Constrcutor01 c3=new Constrcutor01();
		
		System.out.println("The Count of Objects:" +count);                                                                                                    

	}

}
