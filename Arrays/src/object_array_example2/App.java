package object_array_example2;

public class App {
	public static void main(String[] args) {
		Employee e1=new Employee(101,"Sujith",75000);
		Employee e2=new Employee(102,"Akash",55000);
		Employee e3=new Employee(103,"Gopi",45000);
		Employee e4=new Employee(104,"Sanjay",35000);
		
		Employee[] employees= {e1,e2,e3,e4};
		for(int i=0; i<employees.length; i++) {
			System.out.println(employees[i]);
		}

	}

}
