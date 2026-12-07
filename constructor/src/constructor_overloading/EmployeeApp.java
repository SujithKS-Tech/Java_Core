package constructor_overloading;

public class EmployeeApp {
	public static void main(String[] args) {
Employee e1= new Employee(101,"Sujith");
Employee e2=new Employee(102,"sanjay","SDE");
Employee e3=new Employee(103,"Rahul","developer",50000);

System.out.println("------Employee Details----------");
System.out.println("id:"+e1.id);
System.out.println("name:"+e1.name);
System.out.println("designation:"+e1.desc);
System.out.println("salary:"+e1.salary);
e1.desc="manager";
e1.salary=90000;
System.out.println("designation:"+e1.desc);
System.out.println("salary:"+e1.salary);
System.out.println();

System.out.println("------Employee Details----------");
System.out.println("id:"+e2.id);
System.out.println("name:"+e2.name);
System.out.println("designation:"+e2.desc);
e2.salary=75000;
System.out.println("salary:"+e2.salary);
System.out.println();

System.out.println("------Employee Details----------");
System.out.println("id:"+e3.id);
System.out.println("name:"+e3.name);
System.out.println("designation:"+e3.desc);
System.out.println("salary:"+e3.salary);
System.out.println();
}
}
