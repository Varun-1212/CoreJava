//Hierarchical Inheritance
package inheritancetypes;

public class Laptop extends Gadget{

	String brand;
	String color;
	
	Laptop(int price,String brand,String color)
	{
		super(price);
		this.brand=brand;
		this.color=color;
	}
}
