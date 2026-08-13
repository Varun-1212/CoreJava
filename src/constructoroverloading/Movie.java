package constructoroverloading;

public class Movie {
	public Movie()
	{
		System.out.println("hello");
	}

	public static void main(String[] args) {
		System.out.println("from main");
		Movie m=new Movie();
		System.out.println("main ends");
	

	}

}
