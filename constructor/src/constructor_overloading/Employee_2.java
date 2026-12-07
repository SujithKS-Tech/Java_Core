package constructor_overloading;

public class Employee_2 {
	int id;
	String name;
	String desc;
	double salary;
	Employee_2(int id,String name){
		this.id=id;
		this.name=name;
	}
	Employee_2(int id,String name,String desc){
		this.id=id;
		this.name=name;
		this.desc=desc;
	}
	Employee_2(int id,String name,String desc,double salary){
		this.id=id;
		this.name=name;
		this.desc=desc;
		this.salary=salary;
	}
	void Employeedetails() {
		System.out.println("------Employee Details----------");
		System.out.println("id:"+this.id);
		System.out.println("name:"+this.name);
		System.out.println("designation:"+this.desc);
		System.out.println("salary:"+this.salary);
		System.out.println();
	}
}
