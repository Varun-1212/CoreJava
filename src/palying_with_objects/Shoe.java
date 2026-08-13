package palying_with_objects;

public class Shoe {
String brand;
int size;
double price;

Shoe(String brand,int size,double price)
{
	this.brand=brand;
	this.size=size;
	this.price=price;
}
public void print()
{
	System.out.println(brand);
	System.out.println(size);
	System.out.println(price);
	System.out.println("-------------");
}
}
