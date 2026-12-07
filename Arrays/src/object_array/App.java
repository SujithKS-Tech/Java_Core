package object_array;

public class App {
public static void main(String[] args) {
	Student s1=new Student(22,"Sujith");
	Student s2=new Student(23,"Akash");
	Student s3=new Student(24,"gopi");
	
	Student[] students= {s1,s2,s3};
	
	System.out.println(students.length);
	for(int i=0; i<students.length; i++) {
		//for printing address
		System.out.println(students[i]);
		//for printing the actual mail
		int age=students[i].age;
		String name=students[i].name;
		System.out.println(age+" "+name);
	}

	
}
}
