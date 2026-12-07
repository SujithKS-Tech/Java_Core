package Set.Linked_HashSet;

import java.util.Objects;

public class Employee {
int id;
String name;
String email;
double salary;
public Employee(int id, String name, String email, double salary) {
	this.id = id;
	this.name = name;
	this.email = email;
	this.salary = salary;
}

@Override
public String toString() {
	return id+" "+name +" "+email+" "+salary+" ";
}

@Override
public int hashCode() {
	return  email.hashCode();
}


@Override
public boolean equals(Object o) {
    if(o instanceof Employee) {
      Employee e=(Employee)o;
	return this.id==e.id && this.email.equals(e.email);
}
    return false;
    }
}




