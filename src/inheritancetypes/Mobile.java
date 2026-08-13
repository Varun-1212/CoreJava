//Hierarchical Inheritance
package inheritancetypes;

public class Mobile extends Gadget {
	String brand;
	String color;
	
	Mobile(int price,String brand,String color)
	{
		super(price);
		this.brand=brand;
		this.color=color;
	}
}
