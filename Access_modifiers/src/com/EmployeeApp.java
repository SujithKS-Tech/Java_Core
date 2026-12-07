package com;
//Accessing default members from the different class same package
public class EmployeeApp {
	public static void main(String[] args) {
		Employee e1=new Employee();
		System.out.println(e1.salary);
		e1.work();
		
	}
}
