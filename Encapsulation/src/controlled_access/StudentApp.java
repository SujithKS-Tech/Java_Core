package controlled_access;

public class StudentApp {
public static void main(String[] args) {
	Student s1=new Student();
	System.out.println(s1.getAge());
	s1.setAge(22);
	System.out.println(s1.getAge());
	System.out.println(s1.getMarks());
	
}
}
