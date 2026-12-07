package com;

public class BankApp {
public static void main(String[] args) {
	Bank b1=new Bank();
	System.out.println(b1.readAmount());
	b1.modifyAmount(20000);
	System.out.println(b1.readAmount());
}
}
