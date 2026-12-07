package com;

public class MethodExample4 {

//	method with return statement and with parameter.

	public int square(int num) {
		int square = num * num;
		return square;
	}

	public static void main(String[] args) {

		MethodExample4 me4 = new MethodExample4();
		System.out.println(me4.square(5));

	}
}
