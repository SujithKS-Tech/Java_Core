package com;

public class Demo3 {
public static void main(String[] args) {
	String s1=null;
	System.out.println("Start");
	try {
	System.out.println(s1.length());
	}
	catch(NullPointerException e) {
		System.out.println("Null Exception");
	}
	System.out.println("End");
}
}
