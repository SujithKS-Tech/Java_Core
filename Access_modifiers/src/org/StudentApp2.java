package org;
//Accessing public members from the different class different package
import com.Student;
public class StudentApp2 {
	public static void main(String[] args) {
		 Student s1= new Student();
		 System.out.println(s1.age);
		 s1.learn();
	 }
	}

