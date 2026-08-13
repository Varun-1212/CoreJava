package methodchaining;

public class PhoneDriver {

	public static void main(String[] args) {
		Phone p = new Phone();
		p.display().setbrand("Samsung").setprice(20000).display();
		
	}
}
