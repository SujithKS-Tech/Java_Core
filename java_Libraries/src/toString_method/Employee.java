package toString_method;

public class Employee {
	int id;
	String name;
	double salary;
	
	public Employee(int id, String name, double salary ) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee Id : " + id+ "\nEmployee Name: "+name+ "\nEmployee Salary : "+ salary +"\n";
	}
	public static void main(String[] args) {
		Employee e1 = new Employee(101, "Ambani",500000);
		Employee e2 = new Employee(102, "Adani",400000);
		Employee e3 = new Employee(103, "Birla",300000);
		
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);
	}
}
