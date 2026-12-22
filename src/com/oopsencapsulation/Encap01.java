package com.oopsencapsulation;

//Revision Program 
//POJO:PLAIN OLD JAVA OBJECT
//DTO:DATA TRANSFER OBJECT
//MODEL:DATA MODEL

public class Encap01 {

	private long AccountNo;
	private double Balance;
	private String name;

	public void setAccountNo(long AccountNo) {
		this.AccountNo = AccountNo;
	}

	public long getAccountNo() {
		return AccountNo;
	}

	public void setBalance(double Balance) {
		this.Balance = Balance;
	}

	public double getBalance() {
		if (Balance > 0) {
			return Balance;
		}else {
			System.out.println("Invalid Amount");
			return 0.0;
		}
	}

	public void setname(String name) {
		this.name = name;
	}

	public String getname() {
		return name;
	}
}
