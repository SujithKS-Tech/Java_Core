package equals_method;

public class Student {

    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

   @Override
    public boolean equals(Object o) {
        if (o instanceof Student) {
            Student stu = (Student) o;

             return this.age == stu.age
                    && this.name == stu.name;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student(22, "Tom");
        Student s2 = new Student(22, "Tom");

        System.out.println(s1 == s2);//FALSE
        System.out.println(s1.equals(s2));
    }
}