package com.example2;

public class Atm implements AxisBank {
@Override
public void deposit(int amount) {
	System.out.println(amount+"is Deposited");
}
	@Override
	public void withdraw(int amount) {
		System.out.println(amount+"is withdrawn");
	}
}

