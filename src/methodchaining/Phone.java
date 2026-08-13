package methodchaining;

public class Phone {
	private String brand;
	private int price;
	
	Phone(){
		
	}
	public Phone setbrand(String brand) {
		this.brand=brand;
		return this;
	}
	public Phone setprice(int price) {
		this.price=price;
		return this;
	}
	public Phone display() {
		System.out.println(brand);
		System.out.println(price);
		return this;
	}
}
