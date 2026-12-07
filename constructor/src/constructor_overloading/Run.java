package constructor_overloading;

public class Run {
	public static void main(String[] args) {
		Employee_2 e1= new Employee_2(101,"Sujith");
		e1.desc="software engineer";
		e1.salary=85000;
		Employee_2 e2=new Employee_2(102,"sanjay","SDE");
		Employee_2 e3=new Employee_2(103,"Rahul","developer",50000);
		e1.Employeedetails();
		e2.Employeedetails();
		e3.Employeedetails();
	}
	
}
