package com;

public class Son extends Father {
	@Override
	void bike() {
		System.out.println("Son's chapri bike");
	}
	@Override
	void eat() {
		System.out.println("son is eating pizza");
	}
	//New method declared in son class
	void run() {
		System.out.println("Son is running");
	}

}
