package Generics;

import java.util.ArrayList;

public class Movies_List {
	    public static void main(String[] args) {

	        Movie m1 = new Movie("Odysey", "Nolan", "SCI-FI", 9.7);
	        Movie m2 = new Movie("Mungaru Male", "Yograj", "Romantic", 10);
	        Movie m3 = new Movie("Ramayana", "Nitesh", "Epic", 9.5);
	        Movie m4 = new Movie("Toxic", "Geethu", "Period Drama", 8);

	        ArrayList<Movie> movies = new ArrayList<Movie>();
	        movies.add(m1);
	        movies.add(m2);
	        movies.add(m3);
	        movies.add(m4);
	        movies.add(m1);

	        for (Movie m : movies) {
	            System.out.println(m);
	        }
	    }
	}

