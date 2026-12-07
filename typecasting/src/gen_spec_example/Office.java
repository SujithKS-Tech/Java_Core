package gen_spec_example;

public class Office {
void work(Employee e) {
	if(e instanceof Developer) {
		Developer d=(Developer)e;
		
		System.out.println("************************");
		System.out.println("Hired as a Developer");
		System.out.println("company:"+d.company);
		System.out.println("Salary:"+d.devSalary);
		System.out.println("------------------------");
	}else if(e instanceof HR) {
		HR hr=(HR)e;
		
		System.out.println("************************");
		System.out.println("Hired as a HR");
		System.out.println("company:"+hr.company);
		System.out.println("Salary:"+hr.HRSalary);
		System.out.println("------------------------");
	}if(e instanceof Tester) {
		Tester t=(Tester)e;
		
		System.out.println("************************");
		System.out.println("Hired as a Tester");
		System.out.println("company:"+t.company);
		System.out.println("Salary:"+t.TesterSalary);
		System.out.println("------------------------");
	}
}
}
