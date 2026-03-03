package com.Coforge.Day6prj;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Account acc=new Account(1234566,"Stuti","hsbc",7000);
		acc.withDraw(10000);
		acc.deposit(10000);
		acc.withDraw(12000);
}
	}


