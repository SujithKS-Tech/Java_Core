package gen_spec2;

public class App {
	  public static void main(String[] args) {
	        Hotel hotel = new Hotel();
	        Food f = hotel.order(3);
	        System.out.println("Breakfast point  Restaurant");
	        if (f instanceof Idly) {
	            Idly i = (Idly) f;
	            System.out.println("Idly order Placed");
	            System.out.println("Food Type: " + i.type);
	            System.out.println("Bill: " + i.IdlyPrice);
	        }
	        else if (f instanceof Dosa) {
	            Dosa dosa = (Dosa) f;
	            System.out.println("Dosa order Placed");
	            System.out.println("Food Type: " + dosa.type);
	            System.out.println("Bill: " + dosa.DosaPrice);
	        }
	        else if (f instanceof Vada) {
	            Vada vada = (Vada) f;
	            System.out.println("Vada order Placed");
	            System.out.println("Food Type: " + vada.type);
	            System.out.println("Bill: " + vada.VadaPrice);
	        }
	        else {
	            System.out.println("Invalid food choice!");
	        }
	    }
	}
