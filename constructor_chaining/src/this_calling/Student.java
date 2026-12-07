package this_calling;

public class Student {
Student(int age){
	this("Sujith");
	System.out.println("Age:"+age);
}
Student(String name){
	System.out.println("Name:"+name);
}
Student(double height){
	this(22);
	System.out.println("Height:"+height);
}
public static void main(String[] args) {
	Student s1 = new Student(5.7);
}
}
