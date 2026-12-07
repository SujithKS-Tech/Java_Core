package com;

public class MethodExample2 {

//	method with parameter and without return statement

	public void add(int a, int b) {
		int sum = a + b;
		System.out.println("sum is: " + sum);
	}

	public static void main(String[] args) {
		MethodExample2 me1 = new MethodExample2();

//		arguments:- these are the actual values which are passed during calling a function.
		me1.add(20, 12);
		me1.add(23, 230);
		me1.add(44, 56);
	}

}
