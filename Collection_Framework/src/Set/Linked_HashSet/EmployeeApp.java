package Set.Linked_HashSet;

import java.util.LinkedHashSet;

public class EmployeeApp {
public static void main(String[] args) {
	Employee e1=new Employee(101,"Sujith","sujith@gmail.com",75000);
	Employee e2=new Employee(101,"Sanjay","sanjay@gmail.com",55000);
	Employee e3=new Employee(103,"Rahul","Rahul@gmail.com",85000);
	Employee e4=new Employee(104,"Akash","akash@gmail.com",95000);
	Employee e5=new Employee(105,"Gopi","gopi@gmail.com",45000);
	
	LinkedHashSet<Employee> e=new LinkedHashSet<Employee>();
	e.add(e1);
	e.add(e2);
	e.add(e3);
	e.add(e4);
	e.add(e5);
	
	System.out.println("Size:"+e.size());
	for(Employee emp:e) {
		System.out.println(emp);
	}
	
}
}
