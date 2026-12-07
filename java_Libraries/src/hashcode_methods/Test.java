package hashcode_methods;

public class Test {
public static void main(String[] args) {
	Test t1=new Test();
	int result=t1.hashCode();
	System.out.println(result);
	
	Test t2=new Test();
	int result2=t2.hashCode();
	System.out.println(result2);
	
	Test t3=new Test();
	int result3=t3.hashCode();
	System.out.println(result3);
}
}
