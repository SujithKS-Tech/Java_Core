package Linked_List;

public class Employee {
String name;
int id;
double salary;
String department;
public Employee(String name, int id, double salary, String department) {
	this.name = name;
	this.id = id;
	this.salary = salary;
	this.department = department;
}
@Override
public String toString() {
	return "Employee [name=" + name + ", id=" + id + ", salary=" + salary + ", department=" + department + "]";
}



}
