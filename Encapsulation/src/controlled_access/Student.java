package controlled_access;

public class Student {
private int age;
private int marks=85;

public int getAge() {
	return age;
}
public void setAge(int age) {
	if(age>0) {
		this.age=age;
	}else {
		System.out.println("Invalid age");
	}
	
}
public int getMarks() {
	return marks;
}
}
