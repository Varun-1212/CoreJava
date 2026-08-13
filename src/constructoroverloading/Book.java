package constructoroverloading;

public class Book {
	int price;
	
	Book(int price)
	{
		this.price=price;
	}

	public static void main(String[] args) {
		Book b=new Book(100);
		System.out.println(b.price);

	}

}
