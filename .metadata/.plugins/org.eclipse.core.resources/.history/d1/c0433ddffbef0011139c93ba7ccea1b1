package iterator_user_defined_objects;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class App {
	public static void main(String[] args) {
		
		Student s1 = new Student("Tom", 20, 38);
		Student s2 = new Student("Jerry", 22, 46);
		Student s3 = new Student("Sahil", 23, 64);
		Student s4 = new Student("Pritam", 24, 80);
		Student s5 = new Student("Priyanshu", 21, 17);

		Car c1 = new Car("Ferrari", 3645489, "Red");
		Car c2 = new Car("Audi", 36454, "White");

		List<Object> list = new ArrayList<Object>();
		
		list.add(10);
		list.add("Java");
		list.add(s1);
		list.add(s2);
		list.add(s3);
		list.add(s4);
		list.add(s5);
		list.add(c1);
		list.add(c2);
		
		System.out.println(list);
		
		Iterator<Object> itr = list.iterator();
		
		System.out.println();
		System.out.println("All Elements in List");
		for(Object o : list) {
			System.out.println(o);
		}
		
		System.out.println("\nAll Car Objects in List");

		
		while(itr.hasNext()) {
			Object o = itr.next();
			if(o instanceof Student) {
				Student student = (Student) o;
				if(student.marks<50) {
					itr.remove();
				}
				
			}
			else if(o instanceof Car) {
				Car car =(Car)o;
				System.out.println(car);
			}
		}
		
		System.out.println("\n All Elements in List After removal");
		for(Object o : list) {
			System.out.println(o);
		}
	}

}
