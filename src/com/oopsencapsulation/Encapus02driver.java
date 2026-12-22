package com.oopsencapsulation;

public class Encapus02driver {

	public static void main(String[] args) {
		
		Encap01 e1=new Encap01();
		
//		System.out.println(e1.AccountNo);//0
//		System.out.println(e1.Balance);//0.0
//		System.out.println(e1.name);//null
		
		e1.setAccountNo(6234567);
		e1.setBalance(100000.00);
		e1.setname("Chandu");
		
		System.out.println(e1.getAccountNo());
		System.out.println(e1.getBalance());
		System.out.println(e1.getname());
		
		
	}

}
