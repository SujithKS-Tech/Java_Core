package com;

public class MethodExample3 {

//	method without parameter and with return statement

	public String display() {
		return "hello";
	}

	public static void main(String[] args) {

		MethodExample3 me3 = new MethodExample3();

//		type 1 to call method during return statement used
		String s = me3.display();
		System.out.println(s);

//		method 2
		System.out.println(me3.display());
	}
}
