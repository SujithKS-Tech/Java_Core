package exception_example;

public class App {

	    public static void main(String[] args) {

	        Vegetable v = new Potato();
	        
	        /*Brocolli b=(Brocolli)v; CLASS CAST EXCEPTION OCCURS IF WE DO THIS*/

	        System.out.println(v instanceof Potato);     // true
	        System.out.println(v instanceof Brocolli);   // false
	        System.out.println(v instanceof Vegetable);  // true
	        System.out.println(v instanceof Object);     // true

	        System.out.println(new Brocolli() instanceof Brocolli);   // true
	        System.out.println(new Brocolli() instanceof Vegetable);  // true
	        System.out.println(new Brocolli() instanceof Object);     // true

	    }
	}

