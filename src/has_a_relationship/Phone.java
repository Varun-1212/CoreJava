//Early Instantiation
package has_a_relationship;

public class Phone {
String brand;
double price;
String color;
Battery b;
Phone(String brand,double price,String color,String watt)
{
	this.brand=brand;
	this.price=price;
	this.color=color;
	b=new Battery(watt);
}
}
