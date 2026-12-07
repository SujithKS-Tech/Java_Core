package com;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {

		System.out.println("start of program");

		Scanner scan = new Scanner(System.in);
		System.out.print("enter number a:");
		int a = scan.nextInt();
		System.out.print("enter number b:");
		int b = scan.nextInt();
		int c = a * b;
		System.out.println("product of a and b is: " + c);

		System.out.println("end of progrm");
		scan.close();

	}

}
