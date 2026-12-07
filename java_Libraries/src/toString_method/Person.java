package toString_method;

/*Overriding toString() method and changing the implementation*/
public class Person {
	@Override
	public String toString() {
		return "hii Friends";
	}
	
	public static void main(String[] args) {
		Person p1 = new Person();
		System.out.println(p1);  //calls automatically n doesnot need to call it explicitly 
	}
}
