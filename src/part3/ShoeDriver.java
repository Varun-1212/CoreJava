package part3;

import java.util.Objects;

class Shoe {
	String brand;
	int size;
	double price;
	String color;

	Shoe(String brand,int size,double price,String color) {
		this.brand=brand;
		this.size=size;
		this.price=price;
		this.color=color;
	}

	@Override
	public String toString() {
		return "Brand:"+brand+"\nSize:"+size+"\nPrice:"+price+"\nColor:"+color+"\n";
	}
	
	@Override
	public int hashCode() {
		
		return Objects.hash(brand,size,price,color);
	}
	@Override
	public boolean equals(Object o) {
		Shoe s=(Shoe)o;
		return this.brand.equals(s.brand) && this.size==s.size 
				&& this.price==s.price && this.color.equals(s.color);
	}

}

public class ShoeDriver {
	public static void main(String[] args) {
		Shoe s1=new Shoe("Puma", 10, 2000.99, "Black");
		Shoe s2=new Shoe("Puma", 10, 2000.99, "Black");
//		System.out.println(s1);
//		System.out.println(s2);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.equals(s2));
//		System.out.println(Objects.hash("J",12,"Hi"));
//		System.out.println(Objects.hash("J",12,"Hi"));
		
	}
}
