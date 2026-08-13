//Hierarchical inheritance
package inheritancetypes;

public class GadgetDriver {
public static void main(String[] args) {
	
	Laptop l=new Laptop(50000,"Dell","Black");
	Mobile m=new Mobile(20000,"Samsung","Blue");
	
	System.out.println(l.price);
	System.out.println(l.brand);
	System.out.println(l.color);
	
	System.out.println();
	
	System.out.println(m.price);
	System.out.println(m.brand);
	System.out.println(m.color);		
}
}
