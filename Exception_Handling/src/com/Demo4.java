package com;

import java.util.Scanner;

public class Demo4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Start");
		System.out.println("Enter num1:");
		int a=sc.nextInt();
		System.out.println("Enter num2:");
		int b=sc.nextInt();
		try
		{
			System.out.println(a/b);
		}
		catch(ClassCastException e)
		{
			System.out.println("Donot divide by zero");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Invalid  Index");
		}
		catch(NullPointerException e)
		{
			System.out.println("NUll Exception");
		}
		catch(Exception e)
		{
			System.out.println("Hey Idiot Donot divide by zero");
		}
		System.out.println("End");
	}
}

