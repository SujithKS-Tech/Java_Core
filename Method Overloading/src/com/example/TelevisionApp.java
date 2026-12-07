package com.example;

public class TelevisionApp {

	public static void main(String[] args) {

		Television tv1 = new Television();
		tv1.display();
		tv1.display(65);
		tv1.display(80000.0);
		tv1.display(101, "Disney");
		tv1.display("abc", 8);
	}

}
