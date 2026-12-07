package toString_method;

public class Student {
int age;
	
	Student(int age) {
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Age : "+age;
	}
	
	public static void main(String[] args) {
		Student s1 = new Student(20);
		System.out.println(s1);
	}

}
