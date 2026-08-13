package oop;

public class Movie {
	
	String name;
	int budget;
	
	Movie(String name,int budget)
	{
		this.name=name;
		this.budget=budget;
	}
	
	public void display() {
		System.out.println(name);
		System.out.println(budget);
	}
public static void main(String[] args) {
	Movie m1= new Movie("Movie1",100000);
	Movie m2=new Movie("Movie2",50000);
	
	m1.display();
	m2.display();
	
}
}

