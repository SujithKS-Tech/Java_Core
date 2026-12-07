package Linked_List;

import java.util.LinkedList;

public class LLapp {
public static void main(String[] args) {
	
	Employee e1=new Employee("Sujith",101,85000,"Development");
	Employee e2=new Employee("akash",102,65000,"Human Resource");
	Employee e3=new Employee("gopi",103,55000,"Testing");
	Employee e4=new Employee("rahul",104,75000,"devops");
	Employee e5=new Employee("mohith",105,95000,"management");
	LinkedList <Employee> employees=new LinkedList<Employee>();
	
	employees.add(e1);
	employees.add(e2);
	employees.add(e3);
	employees.add(e4);
	employees.add(e5);
	
	
	System.out.println(e1);
	System.out.println(e2);
	System.out.println(e3);
	System.out.println(e4);
	System.out.println(e5);
	
}
}
