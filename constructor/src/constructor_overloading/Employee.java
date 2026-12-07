package constructor_overloading;

public class Employee {
int id;
String name;
String desc;
double salary;
Employee(int id,String name){
	this.id=id;
	this.name=name;
}
Employee(int id,String name,String desc){
	this.id=id;
	this.name=name;
	this.desc=desc;
}
Employee(int id,String name,String desc,double salary){
	this.id=id;
	this.name=name;
	this.desc=desc;
	this.salary=salary;
}
}
