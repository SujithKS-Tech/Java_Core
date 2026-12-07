package com;

public class Demo2 {
	public static void main(String[] args) {
		int marks[]= {80,85,90};
		System.out.println("Start");
		try
		{
		System.out.println(marks[20]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Invalid Index");
		}
		
		System.out.println("End");
	}

}
