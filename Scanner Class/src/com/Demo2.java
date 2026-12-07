package com;

import java.util.Scanner;

public class Demo2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter employee details:");
		System.out.println("Enter ID");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter name");
		String name=sc.nextLine();
		System.out.println("Enter Email");
		String email=sc.nextLine();
		System.out.println("Enter designation");
		String desc=sc.nextLine();
		System.out.println("enter salary");
		double sal=sc.nextDouble();
		System.out.println("---Employee Details---");
		System.out.println(id);
		System.out.println(name);
		System.out.println(email);
		System.out.println(desc);
		System.out.println(sal);
		sc.close();
		
	}

}
