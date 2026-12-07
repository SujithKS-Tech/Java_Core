package single_level;

public class Runner {
public static void main(String[] args) {
	Person p1 = new Person();
	System.out.println(p1.age);
	p1.walk();

Student s1 = new Student();
System.out.println(s1.age);
System.out.println(s1.name);
s1.walk();
s1.learn();
}
}
