package primitive_typecasting;

public class Longexample {
	public static void main(String[] args) {
		/*for byte,short and char, int is automatically typecasted to the
		 * respective type(narrowing) without the typecast operator 
		 * when it is under the range of the byte,short or char respectively
		 * ELSE,if the range exceeds, it is mandatory to use the typecast
		 * operator*/
byte b=25;
short s=56;
char c=65000;
/*long 
 * long datatype-will be considered as int if the value is under the range of int
 * If the value is beyond the range of int,we need to suffix with L or l to treat it as a
 * long type
 */
long l=56234532l;
System.out.println(b);
System.out.println(s);
System.out.println(c);
System.out.println(l);
}
}

