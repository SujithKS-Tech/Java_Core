package org;
//Accessing default members from the different class different  package
//not possible
import com.Employee;
public class EmployeeApp2 {
	public static void main(String[] args) {
		Employee e1=new Employee();
		System.out.println(e1.salary);
		e1.work();
		
	}

}
