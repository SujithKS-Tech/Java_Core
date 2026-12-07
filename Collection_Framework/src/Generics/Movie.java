package Generics;

public class Movie {

	String name;
	String director;
	String genre;
	double rating;
	public Movie(String name, String director, String genre, double rating) {
		this.name = name;
		this.director = director;
		this.genre = genre;
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Movies [name=" + name + ", director=" + director + ", genre=" + genre + ", rating=" + rating + "]";
	}
	
}
