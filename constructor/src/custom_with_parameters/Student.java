package custom_with_parameters;

public class Student {
int age;
Student(int a){
	this.age=a;
}
public static void main(String[] args) {
	Student s1 = new Student(20);

	Student s2 = new Student(30);
	System.out.println(s1.age);
	System.out.println(s2.age);
}
}
