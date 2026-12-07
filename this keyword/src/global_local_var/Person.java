 package global_local_var;

public class Person {
	String name;
	int age;

	public Person(String name, int age) {
//		taking same name of global variables for local variable increases readability
		this.name=name;
		this.age=age;
	}
	
	
	public static void main(String[] args) {
		Person p1=new Person("sujith",22);
		System.out.println(p1.name);
		System.out.println(p1.age);
	}
}
