package polymorphism;

class Book
{
	String name;
	int price;
	String author;
	
	Book(String name)
	{
		this.name=name;
	}
	Book(String name,int price)
	{
		this(name);
		this.price=price;
	}
	Book(String name,int price,String author)
	{
		this(name,price);
		this.author=author;
	}
	
	public void printBookDet()
	{
		if(name!=null)
		{
			System.out.println("Name : "+name);
		}
		if(price!=0)
		{
			System.out.println("Price : "+price);
		}
		if(author!=null)
		{
			System.out.println("Author : "+author);
		}
		System.out.println("-----------------");
	}
	
}
public class Example3 {
	
		public static Book createobject(String name)
		{
			return new Book(name);
		}
		public static Book createobject(String name,int price)
		{
			return new Book(name,price);
		}
		public static Book createobject(String name,int price,String author)
		{
			return new Book(name,price,author);
		}
		
		public static void main(String[] args) {
		
		Book b1=createobject("ABC");
		b1.printBookDet();
		Book b2=createobject("DEF",1200);
		b2.printBookDet();
		Book b3=createobject("GEH",1100,"Someone");
		b3.printBookDet();
	}

}
